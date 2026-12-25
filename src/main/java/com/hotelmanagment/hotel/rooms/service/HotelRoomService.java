package com.hotelmanagment.hotel.rooms.service;

import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeRequestDto;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.entity.RoomType;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class HotelRoomService {
  private final HotelRepository hotelRepository;
  private final RoomTypeRepo roomTypeRepo;

  public HotelRoomService(HotelRepository hotelRepository, RoomTypeRepo roomTypeRepo) {
    this.hotelRepository = hotelRepository;
    this.roomTypeRepo = roomTypeRepo;
  }

  public HotelRoomTypeResponseDto addRoomType(HotelRoomTypeRequestDto data, UUID hotelId) {
    Hotels hotels =
        hotelRepository
            .findById(hotelId)
            .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
    RoomType roomType =
        RoomType.builder()
            .name(data.name())
            .description(data.description())
            .capacity(data.capacity())
            .basePrice(data.basePrice())
            .hotel(hotels)
            .build();

    roomTypeRepo.save(roomType);

    return HotelRoomTypeResponseDto.builder()
        .name(data.name())
        .description(data.description())
        .basePrice(data.basePrice())
        .capacity(data.capacity())
        .build();
  }
}
