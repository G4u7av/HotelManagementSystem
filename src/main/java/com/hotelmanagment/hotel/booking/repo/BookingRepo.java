package com.hotelmanagment.hotel.booking.repo;

import com.hotelmanagment.hotel.booking.entity.Bookings;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** BookingRepo */
@Repository
public interface BookingRepo extends JpaRepository<Bookings, UUID> {
  @EntityGraph(attributePaths = {"hotel", "room"})
  List<Bookings> findByUserId(UUID userId);

  @EntityGraph(attributePaths = {"hotel", "room"})
  Optional<Bookings> findByIdAndUserId(UUID id, UUID userId);
}
