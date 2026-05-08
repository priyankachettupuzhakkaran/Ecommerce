package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.ProductReservation;
@Repository
public interface ReservationRepo extends JpaRepository<ProductReservation, Long> {
	List<ProductReservation> findAllByOrderId(Long orderId);
}
