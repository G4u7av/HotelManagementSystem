package com.hotelmanagment.hotel.rooms.controller;

import com.hotelmanagment.hotel.rooms.service.HotelRoomService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hotels")
public class HotelRoomController {

  private final HotelRoomService hotelRoomService;

  public HotelRoomController(HotelRoomService hotelRoomService) {
    this.hotelRoomService = hotelRoomService;
  }
}
