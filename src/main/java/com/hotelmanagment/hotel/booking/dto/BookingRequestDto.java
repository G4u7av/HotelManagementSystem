package com.hotelmanagment.hotel.booking.dto;

import java.time.Instant;
import java.util.UUID;

/** BookingRequestDto */
public record BookingRequestDto(
    UUID hotelId, UUID roomId, Instant check_in, Instant check_out, String status) {}
