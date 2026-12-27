package com.hotelmanagment.hotel.rooms.dto;

import lombok.Builder;

/** RoomAddRequestDto */
@Builder
public record RoomRequestDto(int roomNumber, String status) {}
