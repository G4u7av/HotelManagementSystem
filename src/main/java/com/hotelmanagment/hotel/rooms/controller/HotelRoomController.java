package com.hotelmanagment.hotel.rooms.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.service.RoomTypeService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hotels")
public class HotelRoomController {

  private final RoomTypeService roomTypeService;

  public HotelRoomController(RoomTypeService roomTypeService) {
    this.roomTypeService = roomTypeService;
  }

  // TODO: craete way to add rooms
  // @PostMapping("/{hotelId}/rooms")
  // public String addRooms(@RequestBody String entity) {
  //
  //   return entity;
  // }

  @GetMapping("/{hotelId}/roomtype")
  public ResponseEntity<ApiResponse<List<HotelRoomTypeResponseDto>>> getHotelRoomType(
      @PathVariable UUID hotelId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                roomTypeService.getHotelRoomsType(hotelId),
                "Hotel room data fetched Successfully"));
  }
}
