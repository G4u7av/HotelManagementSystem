package com.hotelmanagment.hotel.rooms.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeRequestDto;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.service.HotelRoomService;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/roomtype")
public class RoomTypeController {

  private final HotelRoomService hotelRoomService;

  public RoomTypeController(HotelRoomService hotelRoomService) {
    this.hotelRoomService = hotelRoomService;
  }

  @PostMapping("/{hotelId}")
  public ResponseEntity<ApiResponse<HotelRoomTypeResponseDto>> addRoomType(
      @RequestBody HotelRoomTypeRequestDto body, @PathVariable UUID hotelId) {

    return ResponseEntity.status(201)
        .body(
            ApiResponse.success(
                hotelRoomService.addRoomType(body, hotelId), "Hotel Room Type added Successfully"));
  }
}
