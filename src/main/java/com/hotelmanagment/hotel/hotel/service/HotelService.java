package com.hotelmanagment.hotel.hotel.service;

import com.hotelmanagment.hotel.hotel.dto.HotelRequestDto;
import com.hotelmanagment.hotel.hotel.dto.HotelResponseDto;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.user.entity.Users;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class HotelService {

  private final HotelRepository repo;
  private final UserRepository userRepo;

  public HotelService(HotelRepository hotelRepository, UserRepository userRepository) {
    this.repo = hotelRepository;
    this.userRepo = userRepository;
  }

  public List<HotelResponseDto> getAllHotels() {
    List<Hotels> hotels = repo.findAll();

    List<HotelResponseDto> hotelResponseDtos = new ArrayList<>();
    hotels.forEach(hotel -> {
      HotelResponseDto hotelResponseDto =
          HotelResponseDto.builder()
              .id(hotel.getId())
              .name(hotel.getName())
              .description(hotel.getDescription())
              .address(hotel.getAddress())
              .city(hotel.getCity())
              .owner(hotel.getUser())
              .build();
      hotelResponseDtos.add(hotelResponseDto);
    });

    return hotelResponseDtos;
  }

  public HotelResponseDto addHotel(UUID userId, HotelRequestDto data) {
    Users user =
        userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

    Hotels hotels = new Hotels();
    hotels.setName(data.name());
    hotels.setAddress(data.address());
    hotels.setCity(data.city());
    hotels.setDescription(data.description());
    hotels.setUser(user);

    repo.save(hotels);

    return HotelResponseDto.builder()
        .name(data.name())
        .address(data.address())
        .city(data.city())
        .description(data.description())
        .build();
  }
}
