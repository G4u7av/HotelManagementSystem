package com.hotelmanagment.hotel.booking.controller;

import com.hotelmanagment.hotel.booking.dto.BookingRequestDto;
import com.hotelmanagment.hotel.booking.dto.BookingResponseDto;
import com.hotelmanagment.hotel.booking.service.BookingService;
import com.hotelmanagment.hotel.common.ApiResponse;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** BookingController */
@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

  private final BookingService bookingService;

  public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<BookingResponseDto>> addBookings(
      @RequestBody BookingRequestDto entity, @RequestParam UUID userId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(bookingService.addBookings(entity, userId), "Booking sucessfully"));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<BookingResponseDto>>> getBooking(
      @RequestParam UUID userId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(bookingService.getBooking(userId), "Booking fetched sucessfully"));
  }
}
