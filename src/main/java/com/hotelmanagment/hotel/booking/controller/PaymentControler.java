package com.hotelmanagment.hotel.booking.controller;

import com.hotelmanagment.hotel.booking.dto.PaymentVerifyRequestDto;
import com.hotelmanagment.hotel.booking.service.PaymentService;
import com.hotelmanagment.hotel.common.ApiResponse;
import com.razorpay.RazorpayException;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** PaymentControler */
@RestController
@RequestMapping("/api/v1/payment")
public class PaymentControler {
  private final PaymentService paymentService;

  public PaymentControler(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @PostMapping("/verify")
  public ResponseEntity<ApiResponse<String>> postMethodName(
      @RequestBody PaymentVerifyRequestDto body, @RequestParam UUID userId)
      throws RazorpayException {

    return ResponseEntity.status(200)
        .body(ApiResponse.success("success", paymentService.paymentVerify(body, userId)));
  }
}
