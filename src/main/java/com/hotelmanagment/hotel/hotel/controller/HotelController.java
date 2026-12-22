package com.hotelmanagment.hotel.hotel.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.hotel.dto.HotelRequestDto;
import com.hotelmanagment.hotel.hotel.dto.HotelResponseDto;
import com.hotelmanagment.hotel.hotel.service.HotelService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hotel")
public class HotelController {

  private final HotelService hotelService;

  public HotelController(HotelService service) {
    this.hotelService = service;
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<HotelResponseDto>>> getAllHotel() {
    return ResponseEntity.status(200)
        .body(ApiResponse.success(hotelService.getAllHotels(), "Hotel data fetched Successfully"));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<HotelResponseDto>> postMethodName(
      @RequestBody HotelRequestDto body, @RequestParam UUID userId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(hotelService.addHotel(userId, body), "Hotel addded Successfully"));
  }
}
