package com.hotelmanagment.hotel.booking.controller;

import com.hotelmanagment.hotel.booking.dto.BookingRequestDto;
import com.hotelmanagment.hotel.booking.dto.BookingResponseDto;
import com.hotelmanagment.hotel.booking.dto.PaymentInfoResponseDto;
import com.hotelmanagment.hotel.booking.service.BookingService;
import com.hotelmanagment.hotel.common.ApiResponse;
import com.razorpay.RazorpayException;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
      @RequestBody BookingRequestDto entity, @RequestParam UUID userId) throws RazorpayException {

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

  @GetMapping("/{bookingId}")
  public ResponseEntity<ApiResponse<BookingResponseDto>> getBookingDetails(
      @PathVariable UUID bookingId, @RequestParam UUID userId) {
    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                bookingService.getBookingDetails(bookingId, userId),
                "Booking fetched sucessfully"));
  }

  @PostMapping("/{bookingId}/cancel")
  public ResponseEntity<ApiResponse<String>> cancelbooking(
      @PathVariable UUID bookingId, @RequestParam UUID userId) throws RazorpayException {

    bookingService.cancelbooking(bookingId, userId);

    return ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body(ApiResponse.success("Cancelled", "Sucessfully cancelled"));
  }

  @GetMapping("/{bookingId}/payments")
  public ResponseEntity<ApiResponse<PaymentInfoResponseDto>> getPaymentDetails(
      @PathVariable UUID bookingId, @RequestParam UUID userId) {
    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                bookingService.getPaymentInfo(bookingId, userId), "Info fetched sucessfully"));
  }
}
