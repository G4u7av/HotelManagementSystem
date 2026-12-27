package com.hotelmanagment.hotel.rooms.repo;

import com.hotelmanagment.hotel.rooms.entity.Room;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepo extends JpaRepository<Room, UUID> {

  boolean existsByRoomType_Hotel_IdAndRoomNumber(UUID hotelId, int roomNumber);

  Optional<Room> findByIdAndRoomType_Hotel_Id(UUID roomId, UUID hotelId);
}
