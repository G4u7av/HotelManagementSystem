package com.hotelmanagment.hotel.booking.service;

import com.hotelmanagment.hotel.booking.dto.BookingRequestDto;
import com.hotelmanagment.hotel.booking.dto.BookingResponseDto;
import com.hotelmanagment.hotel.booking.entity.Bookings;
import com.hotelmanagment.hotel.booking.repo.BookingRepo;
import com.hotelmanagment.hotel.exception.BookingConflictException;
import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.entity.Room;
import com.hotelmanagment.hotel.rooms.repo.RoomRepo;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import com.hotelmanagment.hotel.user.entity.Users;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

/** BookingService */
@Service
public class BookingService {

  private final HotelRepository hotelRepository;
  private final RoomRepo roomRepo;
  private final RoomTypeRepo roomTypeRepo;
  private final BookingRepo bookingRepo;
  private final UserRepository userRepository;

  public BookingService(
      UserRepository userRepository,
      HotelRepository hotelRepository,
      RoomRepo roomRepo,
      RoomTypeRepo roomTypeRepo,
      BookingRepo bookingRepo) {
    this.hotelRepository = hotelRepository;
    this.roomRepo = roomRepo;
    this.roomTypeRepo = roomTypeRepo;
    this.bookingRepo = bookingRepo;
    this.userRepository = userRepository;
  }

  public BookingResponseDto addBookings(BookingRequestDto data, UUID userId) {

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
            .status("Booked")
            .checkIn(data.check_in())
            .checkOut(data.check_out())
            .totalAmount(new BigDecimal(100.0))
            .build();

    Bookings bookedData = bookingRepo.save(bookings);

    r.setStatus("booked");
    roomRepo.save(r);

    return BookingResponseDto.builder()
        .bookingId(bookedData.getId())
        .hotelName(hotels.getName())
        .roomType(r.getRoomType().getName())
        .roomNumber(r.getRoomNumber())
        .amount(bookedData.getTotalAmount())
        .status("Booked")
        .checkIn(data.check_in())
        .checkOut(data.check_out())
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

  public void cancelbooking(UUID bookingId, UUID userId) {
    Bookings bookings =
        bookingRepo
            .findByIdAndUserId(bookingId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Booking does note exist"));

    bookings.setStatus("Cancelled");
    Room room =
        roomRepo
            .findById(bookings.getRoom().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Room does note exist"));
    room.setStatus("Ready");

    bookingRepo.save(bookings);
    roomRepo.save(room);
  }
}
