package com.priyanka.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.userservice.dto.ApiResponse;
import com.priyanka.userservice.dto.LoginRequest;
import com.priyanka.userservice.dto.LoginResponse;
import com.priyanka.userservice.dto.RegisterRequest;
import com.priyanka.userservice.dto.RegisterResponse;
import com.priyanka.userservice.service.AuthService;

@RestController
@RequestMapping("/users")
public class AuthController {
	@Autowired
	private AuthService service;
	@Autowired
	private Environment environment;

   
	@GetMapping("/test")
	public String get() {
		 return "Running on port " 
		           + environment.getProperty("server.port");
	}
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest req) {
		System.out.println("Controller hit");
		RegisterResponse res = service.register(req);
		System.out.println(req.getUsername());
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<RegisterResponse>("Registration successful", res));
	}
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
		String res = service.login(req);
		return ResponseEntity.ok(new ApiResponse<>("user logged in successfully",res));
	}

}
