package com.priyanka.paymentservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.priyanka.paymentservice.entity.Payment;
import com.priyanka.paymentservice.repository.PaymentRepo;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
@Service
public class PaymentService {
	@Autowired
	private PaymentRepo repo;

	public Payment processPayment(Long orderId, Long amount) throws Exception{
		PaymentIntentCreateParams params = PaymentIntentCreateParams
				.builder()
				.setAmount(amount)
				.setCurrency("inr")
				.addPaymentMethodType("card")
				.putMetadata("orderId", orderId.toString())
				.build();
		PaymentIntent intent = PaymentIntent.create(params);
		Payment payment = new Payment();
		payment.setAmount(amount);
		payment.setOrderId(orderId);
		payment.setCurrency("inr");
		payment.setStripePaymentIntentId(intent.getId());
		payment.setStatus("created");
		payment.setClientSecret(intent.getClientSecret());
		return repo.save(payment);
		
		
	}

}
