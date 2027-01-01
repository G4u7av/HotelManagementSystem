package com.hotelmanagment.hotel.booking.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.Builder;

/** BookingResponseDto */
@Builder
public record BookingResponseDto(
    UUID bookingId,
    String hotelName,
    String roomType,
    Integer roomNumber,
    BigDecimal amount,
    String razorpayKeyId,
    UUID paymentId,
    String status,
    String orderId,
    Instant checkIn,
    Instant checkOut) {}
