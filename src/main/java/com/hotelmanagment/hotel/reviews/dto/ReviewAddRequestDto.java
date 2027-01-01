package com.hotelmanagment.hotel.reviews.dto;

import lombok.Builder;

/** ReviewAddRequestDto */
@Builder
public record ReviewAddRequestDto(Integer rating, String comment) {}
