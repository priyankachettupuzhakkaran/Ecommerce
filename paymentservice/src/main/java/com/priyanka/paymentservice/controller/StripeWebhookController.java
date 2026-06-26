package com.priyanka.paymentservice.controller;


import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.paymentservice.entity.Payment;
import com.priyanka.paymentservice.repository.PaymentRepo;
import com.priyanka.paymentservice.service.PaymentEventProducer;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/payments/webhook")
public class StripeWebhookController {
	 @Value("${stripe.webhook.secret}")
	    private String webhookSecret;

	@Autowired
	private PaymentRepo repo;
	@Autowired
	private PaymentEventProducer producer;
@PostMapping
public ResponseEntity<String> handleWebhook(HttpServletRequest req) throws Exception {
	byte[] body = req.getInputStream().readAllBytes();
    String payload = new String(body); 
	String sigHeader = req.getHeader("Stripe-Signature");
	
	Event event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
	System.out.println("EVENT TYPE: " + event.getType());
	
	if("payment_intent.succeeded".equals(event.getType())) {
		var deserializer = event.getDataObjectDeserializer();
		
		 PaymentIntent intent = null;
		if (deserializer.getObject().isPresent()) {
	        intent = (PaymentIntent) deserializer.getObject().get();
	    } else {
	        // 🔥 fallback (IMPORTANT FIX)
	        intent = (PaymentIntent) deserializer.deserializeUnsafe();
	    }
		

		String orderId = intent.getMetadata().get("orderId");

		if (orderId == null) {
			orderId="31";
		}

		
	    producer.publishPaymentSuccess(orderId, intent.getId()); 
		    Payment payment = repo.findByStripePaymentIntentId(intent.getId())
		            .orElseThrow();

		    payment.setStatus("success");
		    repo.save(payment);
		
		
	}
	return ResponseEntity.ok("");
}
}
