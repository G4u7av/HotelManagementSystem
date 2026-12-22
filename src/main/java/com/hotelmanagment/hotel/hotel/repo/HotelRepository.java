package com.hotelmanagment.hotel.hotel.repo;

import com.hotelmanagment.hotel.hotel.entity.Hotels;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotels, UUID> {
  @EntityGraph(attributePaths = "user")
  List<Hotels> findAll();
}
