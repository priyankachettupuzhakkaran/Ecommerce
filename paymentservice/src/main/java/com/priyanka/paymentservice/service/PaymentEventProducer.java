package com.priyanka.paymentservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.priyanka.paymentservice.dto.PaymentEvent;
@Service
public class PaymentEventProducer {
	@Autowired
	private KafkaTemplate<String, PaymentEvent> kafkaTemplate;
	public void publishPaymentSuccess(String orderId, String paymentIntentId) {
		System.out.println("working");
		PaymentEvent event = new PaymentEvent();
		 	event.setOrderId(orderId);
	        event.setPaymentIntentId(paymentIntentId);
	        event.setStatus("SUCCESS");

	        kafkaTemplate.send("payment-success", event);
	}

}
