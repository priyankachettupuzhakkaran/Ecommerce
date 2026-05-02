package com.priyanka.userservice.dto;

public class RegisterRequest {
	private String username;
	private String password;
	private String role;
	private String status;
	
	public RegisterRequest() {
		super();
	}
	public RegisterRequest(String username, String password, String role, String status) {
		super();
		this.username = username;
		this.password = password;
		this.role = role;
		this.status = status;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
