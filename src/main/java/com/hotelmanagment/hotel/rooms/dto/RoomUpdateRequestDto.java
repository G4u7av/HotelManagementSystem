package com.hotelmanagment.hotel.rooms.dto;

import java.util.UUID;

/** InnerRoomUpdateRequestDto */
public record RoomUpdateRequestDto(String status, UUID roomTypeId) {}
