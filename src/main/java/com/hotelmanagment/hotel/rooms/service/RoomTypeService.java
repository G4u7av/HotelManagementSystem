package com.hotelmanagment.hotel.rooms.service;

import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.dto.RoomResponseDto;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RoomTypeService {

  private final HotelRepository hotelRepository;
  private final RoomTypeRepo roomTypeRepo;

  public RoomTypeService(HotelRepository hotelRepository, RoomTypeRepo roomTypeRepo) {
    this.hotelRepository = hotelRepository;
    this.roomTypeRepo = roomTypeRepo;
  }

  public List<HotelRoomTypeResponseDto> getHotelRoomsType(UUID hotelId) {

    Hotels hotel =
        hotelRepository
            .findById(hotelId)
            .orElseThrow(() -> new ResourceNotFoundException("Hotel Not found"));

    List<HotelRoomTypeResponseDto> hotelRoomTypeDtos =
        hotel.getRoomTypes().stream()
            .map(data ->
                HotelRoomTypeResponseDto.builder()
                    .id(data.getId())
                    .description(data.getDescription())
                    .name(data.getName())
                    .basePrice(data.getBasePrice())
                    .capacity(data.getCapacity())
                    .rooms(
                        data.getRooms().stream()
                            .map(d ->
                                RoomResponseDto.builder()
                                    .id(d.getId())
                                    .Status(d.getStatus())
                                    .roomNumber(d.getRoomNumber())
                                    .build())
                            .toList())
                    .build())
            .toList();

    return hotelRoomTypeDtos;
  }
}
