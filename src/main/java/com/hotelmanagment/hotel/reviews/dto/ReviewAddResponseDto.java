package com.hotelmanagment.hotel.reviews.dto;

import java.util.UUID;
import lombok.Builder;

/** ReviewAddResponseDto */
@Builder
public record ReviewAddResponseDto(UUID id, Integer rating, String comment) {}
