package com.priyanka.paymentservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.paymentservice.dto.ApiResponse;
import com.priyanka.paymentservice.dto.PaymentRequestDto;
import com.priyanka.paymentservice.entity.Payment;
import com.priyanka.paymentservice.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	@Autowired 
	private PaymentService service;
	@PostMapping("/create")
	public ResponseEntity<ApiResponse<Payment>> createPayment(@RequestParam("orderId") Long orderId, @RequestParam("amount") Long amount) throws Exception  {
		Payment payment=service.processPayment(orderId, amount);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("payment successful", payment));
	}

}
