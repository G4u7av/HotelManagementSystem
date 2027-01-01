package com.hotelmanagment.hotel.booking.service;

import com.hotelmanagment.hotel.booking.dto.PaymentVerifyRequestDto;
import com.hotelmanagment.hotel.booking.entity.Bookings;
import com.hotelmanagment.hotel.booking.entity.Payments;
import com.hotelmanagment.hotel.booking.repo.BookingRepo;
import com.hotelmanagment.hotel.booking.repo.PaymentRepo;
import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.entity.Room;
import com.hotelmanagment.hotel.rooms.repo.RoomRepo;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import java.util.UUID;
import org.springframework.stereotype.Service;

/** PaymentService */
@Service
public class PaymentService {

  private final HotelRepository hotelRepository;
  private final RoomRepo roomRepo;
  private final RoomTypeRepo roomTypeRepo;
  private final BookingRepo bookingRepo;
  private final UserRepository userRepository;
  private final PaymentRepo paymentRepo;

  public PaymentService(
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

  private static final String KEY_SECRET = "";
  private static final String KEY_ID = ""; // Replace with your Key ID

  //
  public String paymentVerify(PaymentVerifyRequestDto body, UUID userId) throws RazorpayException {

    String signature = body.razorpayOrderId() + "|" + body.razorpayPaymentId();
    boolean isValid = Utils.verifySignature(signature, body.razorPaySignature(), KEY_SECRET);

    if (isValid) {
      Bookings bookings =
          bookingRepo
              .findByIdAndUserId(body.bookingId(), userId)
              .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

      Room room =
          roomRepo
              .findById(bookings.getRoom().getId())
              .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

      Payments payments =
          paymentRepo
              .findByOrderId(body.razorpayOrderId())
              .orElseThrow(() -> new ResourceNotFoundException("Order id not found"));
      payments.setTransactionId(body.razorpayPaymentId());

      payments.setStatus("COMPLETED");
      paymentRepo.save(payments);

      bookings.setStatus("BOOKED");
      room.setStatus("BOOKED");

      bookingRepo.save(bookings);
      roomRepo.save(room);

      return "Booking confirmed";

    } else {
      return "is invalid";
    }
  }
}
