package com.hotelmanagment.hotel.rooms.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record RoomResponseDto(UUID id, int roomNumber, String Status) {}
