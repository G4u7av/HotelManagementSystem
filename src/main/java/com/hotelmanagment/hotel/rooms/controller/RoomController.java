package com.hotelmanagment.hotel.rooms.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.rooms.dto.RoomRequestDto;
import com.hotelmanagment.hotel.rooms.dto.RoomResponseDto;
import com.hotelmanagment.hotel.rooms.dto.RoomUpdateRequestDto;
import com.hotelmanagment.hotel.rooms.dto.RoomUpdateResponseDto;
import com.hotelmanagment.hotel.rooms.service.HotelRoomService;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** RoomController */
@RestController
@RequestMapping("/api/v1/hotels")
public class RoomController {
  private final HotelRoomService hotelRoomService;

  public RoomController(HotelRoomService hotelRoomService) {
    this.hotelRoomService = hotelRoomService;
  }

  @PostMapping("/{hotelId}/rooms/{roomTypeId}")
  public ResponseEntity<ApiResponse<RoomResponseDto>> addRooms(
      @RequestBody RoomRequestDto entity,
      @PathVariable UUID hotelId,
      @PathVariable UUID roomTypeId) {

    return ResponseEntity.status(201)
        .body(
            ApiResponse.success(
                hotelRoomService.addRoom(entity, hotelId, roomTypeId), "Room added Successfully"));
  }

  @PatchMapping("/{hotelId}/rooms/{roomId}")
  public ResponseEntity<ApiResponse<RoomUpdateResponseDto>> updateRoom(
      @RequestBody RoomUpdateRequestDto entity,
      @PathVariable UUID hotelId,
      @PathVariable UUID roomId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                hotelRoomService.updateRoom(entity, hotelId, roomId), "Room Updated Successfully"));
  }

  @DeleteMapping("/{hotelId}/rooms/{roomId}")
  public ResponseEntity<ApiResponse<String>> deleteRoom(
      @PathVariable UUID hotelId, @PathVariable UUID roomId) {
    hotelRoomService.deleteRoom(hotelId, roomId);
    return ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body(ApiResponse.success("NO Content", "Room deleted Successfully"));
  }
}
