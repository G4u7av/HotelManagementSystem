package com.hotelmanagment.hotel.rooms.service;

import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeRequestDto;
import com.hotelmanagment.hotel.rooms.dto.HotelRoomTypeResponseDto;
import com.hotelmanagment.hotel.rooms.dto.RoomSummaryResponseDto;
import com.hotelmanagment.hotel.rooms.entity.RoomType;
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
                                RoomSummaryResponseDto.builder()
                                    .id(d.getId())
                                    .status(d.getStatus())
                                    .roomNumber(d.getRoomNumber())
                                    .build())
                            .toList())
                    .build())
            .toList();

    return hotelRoomTypeDtos;
  }

  public HotelRoomTypeResponseDto updateHotelRoomType(
      UUID hotelId, UUID roomTypeId, HotelRoomTypeRequestDto data) {
    RoomType roomType =
        roomTypeRepo
            .findByIdAndHotel_Id(roomTypeId, hotelId)
            .orElseThrow(() -> new ResourceNotFoundException("Room Type does not exist"));

    if (data.name() != null) {
      roomType.setName(data.name());
    }

    if (data.description() != null) roomType.setDescription(data.description());
    if (data.capacity() != null) roomType.setCapacity(data.capacity());
    if (data.basePrice() != null) roomType.setBasePrice(data.basePrice());

    RoomType updatedRoomType = roomTypeRepo.save(roomType);

    return HotelRoomTypeResponseDto.builder()
        .id(updatedRoomType.getId())
        .name(updatedRoomType.getName())
        .description(updatedRoomType.getDescription())
        .basePrice(updatedRoomType.getBasePrice())
        .capacity(updatedRoomType.getCapacity())
        .build();
  }
}
