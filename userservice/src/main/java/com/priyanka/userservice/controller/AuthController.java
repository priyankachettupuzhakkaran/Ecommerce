package com.priyanka.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.userservice.dto.ApiResponse;
import com.priyanka.userservice.dto.LoginRequest;
import com.priyanka.userservice.dto.LoginResponse;
import com.priyanka.userservice.dto.RegisterRequest;
import com.priyanka.userservice.dto.RegisterResponse;
import com.priyanka.userservice.service.AuthService;

@RestController
public class AuthController {
	@Autowired
	private AuthService service;
	@GetMapping("/test")
	public String get() {
		System.out.println("reaching here");
		return "test";
	}
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest req) {
		RegisterResponse res = service.register(req);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<RegisterResponse>("Registration successful", res));
	}
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
		String res = service.login(req);
		return ResponseEntity.ok(new ApiResponse<>("user logged in successfully",res));
	}

}
