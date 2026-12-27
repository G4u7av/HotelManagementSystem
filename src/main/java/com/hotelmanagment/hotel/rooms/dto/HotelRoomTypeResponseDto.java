package com.hotelmanagment.hotel.rooms.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.Builder;

@Builder
public record HotelRoomTypeResponseDto(
    UUID id,
    String name,
    String description,
    BigDecimal basePrice,
    int capacity,
    List<RoomSummaryResponseDto> rooms) {}
