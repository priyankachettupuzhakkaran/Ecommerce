package com.priyanka.paymentservice.service;
import org.springframework.beans.factory.annotation.Autowired;

import com.priyanka.paymentservice.entity.Payment;
import com.priyanka.paymentservice.grpc.PaymentRequest;
import com.priyanka.paymentservice.grpc.PaymentResponse;
import com.priyanka.paymentservice.grpc.PaymentServiceGrpc;

import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class PaymentGrpcService extends PaymentServiceGrpc.PaymentServiceImplBase{
	@Autowired
	private PaymentService service;
	public void createPayment(PaymentRequest request, StreamObserver<PaymentResponse> responseObserver) {
try {
		Payment payment = service.processPayment(Long.valueOf(request.getOrderId()),(long)request.getAmount());
		PaymentResponse response = PaymentResponse.newBuilder().setPaymentIntentId(payment.getStripePaymentIntentId())
				.setClientSecret(payment.getClientSecret())
				.setStatus("Created").build();
	
		responseObserver.onNext(response);
		responseObserver.onCompleted();
		}catch(Exception e) {
			 e.printStackTrace(); 
		        responseObserver.onError(
		            io.grpc.Status.INTERNAL
		                .withDescription(e.getMessage())
		                .asRuntimeException()
		        );
			
		}
	}
}
