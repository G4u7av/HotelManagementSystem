package com.hotelmanagment.hotel.rooms.service;

import com.hotelmanagment.hotel.exception.ConflictException;
import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.rooms.dto.RoomRequestDto;
import com.hotelmanagment.hotel.rooms.dto.RoomResponseDto;
import com.hotelmanagment.hotel.rooms.dto.RoomUpdateRequestDto;
import com.hotelmanagment.hotel.rooms.dto.RoomUpdateResponseDto;
import com.hotelmanagment.hotel.rooms.entity.Room;
import com.hotelmanagment.hotel.rooms.entity.RoomType;
import com.hotelmanagment.hotel.rooms.repo.RoomRepo;
import com.hotelmanagment.hotel.rooms.repo.RoomTypeRepo;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class HotelRoomService {
  private final HotelRepository hotelRepository;
  private final RoomTypeRepo roomTypeRepo;
  private final RoomRepo roomRepo;

  public HotelRoomService(
      HotelRepository hotelRepository, RoomTypeRepo roomTypeRepo, RoomRepo roomRepo) {
    this.hotelRepository = hotelRepository;
    this.roomTypeRepo = roomTypeRepo;
    this.roomRepo = roomRepo;
  }

  public RoomResponseDto addRoom(RoomRequestDto data, UUID hotelId, UUID roomTypeId) {

    RoomType roomType =
        roomTypeRepo
            .findByIdAndHotel_Id(roomTypeId, hotelId)
            .orElseThrow((() -> new ResourceNotFoundException("Room type does not exist")));

    boolean exist = roomRepo.existsByRoomType_Hotel_IdAndRoomNumber(hotelId, data.roomNumber());

    if (exist) {
      throw new ConflictException("Room number exist");
    }

    Room room =
        Room.builder()
            .roomNumber(data.roomNumber())
            .status(data.status())
            .roomType(roomType)
            .build();

    Room r = roomRepo.save(room);

    return RoomResponseDto.builder()
        .id(r.getId())
        .roomNumber(data.roomNumber())
        .status(data.status())
        .name(roomType.getName())
        .basePrice(roomType.getBasePrice())
        .build();
  }

  public RoomUpdateResponseDto updateRoom(RoomUpdateRequestDto data, UUID hotelId, UUID roomId) {

    Room room =
        roomRepo
            .findByIdAndRoomType_Hotel_Id(roomId, hotelId)
            .orElseThrow(() -> new ResourceNotFoundException("Hotel ID not found"));

    if (data.roomTypeId() != null) {
      RoomType roomType =
          roomTypeRepo
              .findByIdAndHotel_Id(data.roomTypeId(), hotelId)
              .orElseThrow(() -> new ResourceNotFoundException("Room Type Not found"));
      room.setRoomType(roomType);
    }

    if (data.status() != null) {
      room.setStatus(data.status());
    }

    Room roomUpdate = roomRepo.save(room);

    return RoomUpdateResponseDto.builder()
        .roomNumber(roomUpdate.getRoomNumber())
        .id(roomUpdate.getId())
        .status(roomUpdate.getStatus())
        .name(roomUpdate.getRoomType().getName())
        .build();
  }

  public void deleteRoom(UUID hotelId, UUID roomId) {

    roomRepo
        .findByIdAndRoomType_Hotel_Id(roomId, hotelId)
        .orElseThrow(() -> new ResourceNotFoundException("Hotel ID not found"));

    roomRepo.deleteById(roomId);
  }
}
