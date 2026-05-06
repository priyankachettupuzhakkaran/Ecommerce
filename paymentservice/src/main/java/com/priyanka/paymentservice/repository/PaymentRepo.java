package com.priyanka.paymentservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.paymentservice.entity.Payment;
@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long> {
	Optional<Payment> findByStripePaymentIntentId(String intendId);
}
