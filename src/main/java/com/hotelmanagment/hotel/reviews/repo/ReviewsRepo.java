package com.hotelmanagment.hotel.reviews.repo;

import com.hotelmanagment.hotel.reviews.entity.Reviews;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/** ReviewsRepo */
public interface ReviewsRepo extends JpaRepository<Reviews, UUID> {

  List<Reviews> findByHotels_Id(UUID hotelId);

  Optional<Reviews> findByIdAndUser_Id(UUID reviewId, UUID userId);

  @Transactional
  long deleteByIdAndUser_id(UUID id, UUID userId);
}
