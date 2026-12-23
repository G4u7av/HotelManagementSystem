package com.hotelmanagment.hotel.hotel.dto;

import com.hotelmanagment.hotel.user.entity.Users;
import java.util.List;
import java.util.UUID;
import lombok.Builder;

@Builder
public record HotelResponseDto(
    UUID id,
    String name,
    String description,
    String address,
    String city,
    Users owner,
    List<ReviewResponse> reviews) {}
