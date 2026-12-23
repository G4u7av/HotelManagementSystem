package com.hotelmanagment.hotel.hotel.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record HotelSummaryResponseDto(
    UUID id, String name, String description, String address, String city) {}
