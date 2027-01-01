package com.hotelmanagment.hotel.booking.service;

import com.hotelmanagment.hotel.booking.dto.BookingRequestDto;
import com.hotelmanagment.hotel.booking.dto.BookingResponseDto;
import com.hotelmanagment.hotel.booking.dto.PaymentInfoResponseDto;
import com.hotelmanagment.hotel.booking.entity.Bookings;
import com.hotelmanagment.hotel.booking.entity.Payments;
import com.hotelmanagment.hotel.booking.repo.BookingRepo;
import com.hotelmanagment.hotel.booking.repo.PaymentRepo;
import com.hotelmanagment.hotel.exception.BookingConflictException;
import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.entity.Room;
import com.hotelmanagment.hotel.rooms.repo.RoomRepo;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import com.hotelmanagment.hotel.user.entity.Users;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Refund;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

/** BookingService */
@Service
public class BookingService {

  private final HotelRepository hotelRepository;
  private final RoomRepo roomRepo;
  private final RoomTypeRepo roomTypeRepo;
  private final BookingRepo bookingRepo;
  private final UserRepository userRepository;
  private final PaymentRepo paymentRepo;

  public BookingService(
      UserRepository userRepository,
      HotelRepository hotelRepository,
      RoomRepo roomRepo,
      RoomTypeRepo roomTypeRepo,
      BookingRepo bookingRepo,
      PaymentRepo paymentRepo) {
    this.hotelRepository = hotelRepository;
    this.roomRepo = roomRepo;
    this.roomTypeRepo = roomTypeRepo;
    this.bookingRepo = bookingRepo;
    this.userRepository = userRepository;
    this.paymentRepo = paymentRepo;
  }

  private static final String KEY_ID = ""; // Replace with your Key ID
  private static final String KEY_SECRET = "";

  @Transactional
  public BookingResponseDto addBookings(BookingRequestDto data, UUID userId)
      throws RazorpayException {

    Room r =
        roomRepo
            .findByIdAndRoomType_Hotel_Id(data.roomId(), data.hotelId())
            .orElseThrow(() -> new ResourceNotFoundException("Room or hotel does not exist "));

    if (!r.getStatus().equalsIgnoreCase("ready")) {
      throw new BookingConflictException("Room already booked");
    }

    Users user =
        userRepository
            .findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("user does not exist"));

    Hotels hotels =
        hotelRepository
            .findById(data.hotelId())
            .orElseThrow(() -> new ResourceNotFoundException("hotel not found"));

    Bookings bookings =
        Bookings.builder()
            .user(user)
            .room(r)
            .hotel(hotels)
            .status("PAYMENT_PENDING")
            .checkIn(data.check_in())
            .checkOut(data.check_out())
            .totalAmount(r.getRoomType().getBasePrice())
            .build();

    Bookings bookedData = bookingRepo.save(bookings);

    r.setStatus("booked");
    roomRepo.save(r);

    BigDecimal amount = bookedData.getTotalAmount().multiply(new BigDecimal(100.0));
    RazorpayClient razorpayClient = new RazorpayClient(KEY_ID, KEY_SECRET);

    JSONObject orderRequest = new JSONObject();
    orderRequest.put("amount", amount);
    orderRequest.put("currency", "INR");

    Order order = razorpayClient.orders.create(orderRequest);

    Payments payments =
        Payments.builder()
            .status("PAYMENT_PENDING")
            .orderId(order.get("id"))
            .amount(amount)
            .bookings(bookedData)
            .method("Razor Pay")
            .build();

    Payments paymentData = paymentRepo.save(payments);

    return BookingResponseDto.builder()
        .bookingId(bookedData.getId())
        .hotelName(hotels.getName())
        .roomType(r.getRoomType().getName())
        .roomNumber(r.getRoomNumber())
        .amount(bookedData.getTotalAmount().multiply(new BigDecimal(100.0)))
        .status("PAYMENT_PENDING")
        .razorpayKeyId(KEY_ID)
        .checkIn(data.check_in())
        .paymentId(paymentData.getId())
        .checkOut(data.check_out())
        .orderId(order.get("id"))
        .build();
  }

  public List<BookingResponseDto> getBooking(UUID userId) {
    List<Bookings> bookings = bookingRepo.findByUserId(userId);
    List<BookingResponseDto> bookingResponseDtos =
        bookings.stream()
            .map(data ->
                BookingResponseDto.builder()
                    .bookingId(data.getId())
                    .hotelName(data.getHotel().getName())
                    .roomType(data.getRoom().getRoomType().getName())
                    .roomNumber(data.getRoom().getRoomNumber())
                    .status(data.getStatus())
                    .checkIn(data.getCheckIn())
                    .checkOut(data.getCheckOut())
                    .build())
            .toList();

    return bookingResponseDtos;
  }

  public BookingResponseDto getBookingDetails(UUID bookingId, UUID userId) {
    // Users user =
    //     userRepository
    //         .findById(userId)
    //         .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    Bookings bookings =
        bookingRepo
            .findByIdAndUserId(bookingId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Booking does note exist"));

    return BookingResponseDto.builder()
        .bookingId(bookings.getId())
        .hotelName(bookings.getHotel().getName())
        .roomType(bookings.getRoom().getRoomType().getName())
        .roomNumber(bookings.getRoom().getRoomNumber())
        .amount(bookings.getTotalAmount())
        .status(bookings.getStatus())
        .checkIn(bookings.getCheckIn())
        .checkOut(bookings.getCheckOut())
        .build();
  }

  public void cancelbooking(UUID bookingId, UUID userId) throws RazorpayException {
    Bookings bookings =
        bookingRepo
            .findByIdAndUserId(bookingId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Booking does note exist"));

    bookings.setStatus("CANCELLED");
    Room room =
        roomRepo
            .findById(bookings.getRoom().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Room does note exist"));
    room.setStatus("Ready");

    Payments payments =
        paymentRepo
            .findByBookings_Id(bookingId)
            .orElseThrow(() -> new ResourceNotFoundException("payment does not exist"));

    createRefund(payments.getTransactionId(), payments.getAmount());
    payments.setStatus("REFUNDED");
    paymentRepo.save(payments);
    bookingRepo.save(bookings);
    roomRepo.save(room);
  }

  public Refund createRefund(String razorpayPaymentId, BigDecimal amount) throws RazorpayException {

    RazorpayClient razorpayClient = new RazorpayClient(KEY_ID, KEY_SECRET);

    JSONObject refundRequest = new JSONObject();

    refundRequest.put("amount", amount);
    refundRequest.put("speed", "normal");

    JSONObject notes = new JSONObject();
    notes.put("reason", "Hotel booking cancelled");

    refundRequest.put("notes", notes);

    return razorpayClient.payments.refund(razorpayPaymentId, refundRequest);
  }

  public PaymentInfoResponseDto getPaymentInfo(UUID bookingId, UUID userId) {
    bookingRepo
        .findByIdAndUserId(bookingId, userId)
        .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

    Payments payments =
        paymentRepo
            .findByBookings_Id(bookingId)
            .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

    return PaymentInfoResponseDto.builder()
        .bookindId(bookingId)
        .paymentId(payments.getId())
        .status(payments.getStatus())
        .amount(payments.getAmount())
        .transactionId(payments.getTransactionId())
        .build();
  }
}
