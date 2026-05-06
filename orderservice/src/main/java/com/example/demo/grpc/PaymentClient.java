package com.example.demo.grpc;

import org.springframework.stereotype.Service;

import com.priyanka.paymentservice.grpc.PaymentRequest;
import com.priyanka.paymentservice.grpc.PaymentResponse;
import com.priyanka.paymentservice.grpc.PaymentServiceGrpc;

import net.devh.boot.grpc.client.inject.GrpcClient;

@Service
public class PaymentClient {
	@GrpcClient("payment-service")
	private PaymentServiceGrpc.PaymentServiceBlockingStub stub;
	public PaymentResponse createPayment(Long orderId, double amount) {
		PaymentRequest request = PaymentRequest.newBuilder()
				.setOrderId(orderId.toString())
				.setAmount(amount)
				.build();
		return stub.createPayment(request);
	}
	

}
