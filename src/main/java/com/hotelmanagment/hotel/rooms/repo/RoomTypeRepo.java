package com.hotelmanagment.hotel.rooms.repo;

import com.hotelmanagment.hotel.rooms.entity.RoomType;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomTypeRepo
    extends JpaRepository<RoomType, UUID>, JpaSpecificationExecutor<RoomType> {
  Optional<RoomType> findByIdAndHotel_Id(UUID roomTypeId, UUID hotelId);
}
