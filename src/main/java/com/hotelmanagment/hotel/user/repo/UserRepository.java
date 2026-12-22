package com.hotelmanagment.hotel.user.repo;

import com.hotelmanagment.hotel.user.entity.Users;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, UUID> {}
