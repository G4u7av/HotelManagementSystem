package com.hotelmanagment.hotel.booking.dto;

import java.util.UUID;

/** PaymentVerifyRequestDto */
public record PaymentVerifyRequestDto(
    UUID bookingId, String razorpayPaymentId, String razorpayOrderId, String razorPaySignature) {}
