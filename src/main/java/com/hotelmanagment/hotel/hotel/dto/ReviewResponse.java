package com.hotelmanagment.hotel.hotel.dto;

import java.util.UUID;
import lombok.Builder;

@Builder
public record ReviewResponse(UUID id, String userName, int rating, String comment) {}
