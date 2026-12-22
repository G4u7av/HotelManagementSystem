package com.hotelmanagment.hotel.hotel.dto;

import lombok.Builder;

@Builder
public record HotelRequestDto(String name, String description, String address, String city) {}
