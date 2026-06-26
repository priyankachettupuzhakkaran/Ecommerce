package com.priyanka.userservice.service;



import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.priyanka.userservice.Exception.UserAlreadyExistsException;
import com.priyanka.userservice.dto.LoginRequest;
import com.priyanka.userservice.dto.RegisterRequest;
import com.priyanka.userservice.dto.RegisterResponse;
import com.priyanka.userservice.entity.User;
import com.priyanka.userservice.entity.UserRole;
import com.priyanka.userservice.repository.RoleRepository;
import com.priyanka.userservice.repository.UserRepository;
import com.common.security.JwtUtil; 

@Service
public class AuthService {
	@Autowired
	private UserRepository repo;
	@Autowired
	private AuthenticationManager authManager;
	@Autowired
	private RoleRepository roleRepo;
	@Autowired 
	private JwtUtil jwtUtil;
	private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
	public RegisterResponse register(RegisterRequest req) {
		User existingUser = repo.findByUsername(req.getUsername());
		if(existingUser!= null) {
			throw new UserAlreadyExistsException("user already exists try logging in");
		}
		User user = new User();
		user.setUsername(req.getUsername());
		user.setPassword(passwordEncoder.encode(req.getPassword()));
		user.setStatus(req.getStatus());
		UserRole role = roleRepo.findByName(req.getRole());
		user.setRole(role);
		User createdUser = repo.save(user);
		RegisterResponse response = new RegisterResponse();
		response.setId(createdUser.getId());
		response.setUsername(createdUser.getUsername());
		response.setStatus(createdUser.getStatus());
		response.setRole(createdUser.getRole().getName());
		return response;
		
		
	}
	public String login(LoginRequest req) {
		System.out.println("reaching here");
		try {
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
		if(authentication.isAuthenticated()) {
			Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

		    String role = authorities.stream()
		            .map(GrantedAuthority::getAuthority)
		            .findFirst()   // or collect multiple if needed
		            .orElse("USER");
			return jwtUtil.generateToken(req.getUsername(), role);
		}
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return "user not authenticated";
		
	}
	
//
}
