package com.hotelmanagment.hotel.rooms.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeRequestDto;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.service.HotelRoomService;
import com.hotelmanagment.hotel.rooms.service.RoomTypeService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hotels")
public class RoomTypeController {

  private final HotelRoomService hotelRoomService;
  private final RoomTypeService roomTypeService;

  public RoomTypeController(HotelRoomService hotelRoomService, RoomTypeService roomTypeService) {
    this.hotelRoomService = hotelRoomService;
    this.roomTypeService = roomTypeService;
  }

  @PostMapping("/{hotelId}/room-types")
  public ResponseEntity<ApiResponse<HotelRoomTypeResponseDto>> addRoomType(
      @RequestBody HotelRoomTypeRequestDto body, @PathVariable UUID hotelId) {

    return ResponseEntity.status(201)
        .body(
            ApiResponse.success(
                roomTypeService.addRoomType(body, hotelId), "Hotel Room Type added Successfully"));
  }

  @GetMapping("/{hotelId}/room-types")
  public ResponseEntity<ApiResponse<List<HotelRoomTypeResponseDto>>> getHotelRoomType(
      @PathVariable UUID hotelId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                roomTypeService.getHotelRoomsType(hotelId),
                "Hotel room data fetched Successfully"));
  }

  @PatchMapping("/{hotelId}/room-types/{roomTypeId}")
  public ResponseEntity<ApiResponse<HotelRoomTypeResponseDto>> updateHotelRoomType(
      @PathVariable UUID hotelId,
      @PathVariable UUID roomTypeId,
      @RequestBody HotelRoomTypeRequestDto body) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                roomTypeService.updateHotelRoomType(hotelId, roomTypeId, body),
                "Room Type updated Successfully"));
  }
}
