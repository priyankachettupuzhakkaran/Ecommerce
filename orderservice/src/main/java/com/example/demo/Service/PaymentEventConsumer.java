package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Order;
import com.example.demo.Repository.OrderRepository;
import com.example.demo.dto.PaymentEvent;

@Service
public class PaymentEventConsumer {
	@Autowired
	private OrderRepository repo;
	@KafkaListener(topics = "payment-success", groupId="order-group")
	public void handlePaymentSuccess(PaymentEvent event) {
		 Long orderId = Long.valueOf(event.getOrderId());
		 Order order = repo.findById(orderId).orElseThrow();
		 if (!"PAID".equals(order.getStatus())) {
			 order.setStatus("PAID");
			 repo.save(order);
			 System.out.println("✅ Order " + orderId + " marked as PAID");
		 }

	}

}
