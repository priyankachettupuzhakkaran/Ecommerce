package com.priyanka.userservice.dto;

public class RegisterResponse {
	private long id;
	private String username;
	private String role;
	private String status;
	public RegisterResponse() {
		super();
	}
	public RegisterResponse(long id, String username, String role, String status) {
		super();
		this.id = id;
		this.username = username;
		
		this.role = role;
		this.status = status;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
