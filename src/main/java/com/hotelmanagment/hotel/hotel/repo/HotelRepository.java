package com.hotelmanagment.hotel.hotel.repo;

import com.hotelmanagment.hotel.hotel.entity.Hotels;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository
    extends JpaRepository<Hotels, UUID>, JpaSpecificationExecutor<Hotels> {
  @EntityGraph(attributePaths = "user")
  List<Hotels> findAll();

  @EntityGraph(attributePaths = {"user", "roomTypes", "roomTypes.rooms"})
  Optional<Hotels> findById(UUID id);
}
