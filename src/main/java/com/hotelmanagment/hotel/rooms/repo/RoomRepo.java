package com.hotelmanagment.hotel.rooms.repo;

import com.hotelmanagment.hotel.rooms.entity.Room;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepo extends JpaRepository<Room, UUID> {}
