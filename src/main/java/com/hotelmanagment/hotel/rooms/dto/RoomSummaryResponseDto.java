package com.hotelmanagment.hotel.rooms.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record RoomSummaryResponseDto(UUID id, int roomNumber, String status) {}
