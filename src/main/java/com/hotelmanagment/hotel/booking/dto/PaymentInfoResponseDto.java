package com.hotelmanagment.hotel.booking.dto;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.Builder;

/** PaymentInfoResponseDto */
@Builder
public record PaymentInfoResponseDto(
    UUID bookindId, UUID paymentId, BigDecimal amount, String transactionId, String status) {}
