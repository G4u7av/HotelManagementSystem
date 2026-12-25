package com.hotelmanagment.hotel.hotel.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.hotel.dto.HotelRequestDto;
import com.hotelmanagment.hotel.hotel.dto.HotelResponseDto;
import com.hotelmanagment.hotel.hotel.dto.HotelSummaryResponseDto;
import com.hotelmanagment.hotel.hotel.service.HotelService;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
  public ResponseEntity<ApiResponse<Page<HotelSummaryResponseDto>>> getAllHotel(
      @RequestParam(required = false) String query,
      @RequestParam(required = false) String city,
      @RequestParam(required = false) Long guests,
      @RequestParam(required = false) Double minPrice,
      @RequestParam(required = false) Double maxPrice,
      @PageableDefault(size = 10, sort = "name") Pageable paging) {
    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                hotelService.getAllHotels(query, city, guests, minPrice, maxPrice, paging),
                "Hotel data fetched Successfully"));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<HotelResponseDto>> addHotel(
      @RequestBody HotelRequestDto body, @RequestParam UUID userId) {

    return ResponseEntity.status(201)
        .body(
            ApiResponse.success(hotelService.addHotel(userId, body), "Hotel addded Successfully"));
  }

  @PatchMapping("/{hotelId}")
  public ResponseEntity<ApiResponse<HotelResponseDto>> editHotel(
      @RequestBody HotelRequestDto body, @RequestParam UUID userId, @PathVariable UUID hotelId) {
    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                hotelService.editHotel(userId, body, hotelId), "Hotel data edited Successfully"));
  }

  @GetMapping("/{hotelId}")
  public ResponseEntity<ApiResponse<HotelResponseDto>> getHotelDetails(@PathVariable UUID hotelId) {
    return ResponseEntity.status(200)
        .body(ApiResponse.success(hotelService.hotelDetails(hotelId), "Data fetched Successfully"));
  }
}
