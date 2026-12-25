package com.hotelmanagment.hotel.rooms.dto;

import java.math.BigDecimal;

public record HotelRoomTypeRequestDto(
    String name, String description, int capacity, BigDecimal basePrice) {}
