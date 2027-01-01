package com.hotelmanagment.hotel.reviews.dto;

import java.util.List;
import lombok.Builder;

/** ReviewGetResponseDto */
@Builder
public record ReviewGetResponseDto(List<ReviewAddResponseDto> reviews) {}
