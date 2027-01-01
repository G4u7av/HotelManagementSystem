package com.hotelmanagment.hotel.booking.repo;

import com.hotelmanagment.hotel.booking.entity.Payments;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<Payments, UUID> {
  Optional<Payments> findByOrderId(String orderId);

  Optional<Payments> findByBookings_Id(UUID bookingId);
}
