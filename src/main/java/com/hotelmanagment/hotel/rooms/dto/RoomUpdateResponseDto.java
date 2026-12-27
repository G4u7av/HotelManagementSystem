package com.hotelmanagment.hotel.rooms.dto;

import java.util.UUID;
import lombok.Builder;

/** RoomUpdateResponseDto */
@Builder
public record RoomUpdateResponseDto(UUID id, int roomNumber, String status, String name) {}
