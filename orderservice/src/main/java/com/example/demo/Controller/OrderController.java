package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.OrderService;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;

@RestController
public class OrderController {
	@Autowired
	private OrderService service;
	@PostMapping("/createOrder")
	public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestBody OrderRequest req) {
		OrderResponse response = service.createOrder(req);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Order Created", response));
		
	}
	@GetMapping("/test")
	public String test() {
	    System.out.println("CONTROLLER HIT");
	    return "OK";
	}
}
