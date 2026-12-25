package com.hotelmanagment.hotel.hotel.service;

import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.exception.UnauthorizedException;
import com.hotelmanagment.hotel.hotel.dto.HotelRequestDto;
import com.hotelmanagment.hotel.hotel.dto.HotelResponseDto;
import com.hotelmanagment.hotel.hotel.dto.HotelSummaryResponseDto;
import com.hotelmanagment.hotel.hotel.dto.ReviewResponse;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.hotel.specification.HotelSpecification;
import com.hotelmanagment.hotel.user.entity.Users;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class HotelService {

  private final HotelRepository repo;
  private final UserRepository userRepo;

  public HotelService(HotelRepository hotelRepository, UserRepository userRepository) {
    this.repo = hotelRepository;
    this.userRepo = userRepository;
  }

  public Page<HotelSummaryResponseDto> getAllHotels(
      String query, String city, Long guests, Double minPrice, Double maxPrice, Pageable pageable) {

    Specification<Hotels> spec =
        Specification.where(HotelSpecification.hasQuery(query))
            .and(HotelSpecification.hasCity(city))
            .and(HotelSpecification.hasGuests(guests))
            .and(HotelSpecification.hasPriceRange(minPrice, maxPrice));

    Page<Hotels> hotels = repo.findAll(spec, pageable);

    return hotels.map(hotel ->
        HotelSummaryResponseDto.builder()
            .id(hotel.getId())
            .name(hotel.getName())
            .description(hotel.getDescription())
            .address(hotel.getAddress())
            .city(hotel.getCity())
            .build());
  }

  public HotelResponseDto addHotel(UUID userId, HotelRequestDto data) {
    Users user =
        userRepo
            .findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("user not found"));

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

  public HotelResponseDto editHotel(UUID userId, HotelRequestDto data, UUID hotelId) {
    Hotels hotels =
        repo.findById(hotelId).orElseThrow(() -> new RuntimeException("Hotel Not found"));
    if (!hotels.getUser().getId().equals(userId)) {
      throw new UnauthorizedException("Unauthorized");
    }

    if (data.description() != null) {
      hotels.setDescription(data.description());
    }

    if (data.name() != null) {
      hotels.setName(data.name());
    }

    if (data.address() != null) {
      hotels.setAddress(data.address());
    }
    if (data.city() != null) {
      hotels.setCity(data.city());
    }

    repo.save(hotels);

    return HotelResponseDto.builder()
        .name(data.name())
        .address(data.address())
        .city(data.city())
        .description(data.description())
        .build();
  }

  public HotelResponseDto hotelDetails(UUID userId) {

    Hotels hotels =
        repo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));

    return HotelResponseDto.builder()
        .id(hotels.getId())
        .name(hotels.getName())
        .address(hotels.getAddress())
        .city(hotels.getCity())
        .description(hotels.getDescription())
        .owner(hotels.getUser())
        .reviews(
            hotels.getReviews().stream()
                .map(review ->
                    ReviewResponse.builder()
                        .id(review.getId())
                        .userName(
                            review.getUser().getFirst_name()
                                + " "
                                + review.getUser().getLast_name())
                        .rating(review.getRating())
                        .comment(review.getComment())
                        .build())
                .toList())
        .build();
  }
}
