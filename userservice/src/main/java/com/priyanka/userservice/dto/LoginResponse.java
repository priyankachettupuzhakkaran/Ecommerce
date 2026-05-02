package com.priyanka.userservice.dto;

public class LoginResponse {
    private String name;

	public LoginResponse() {
		super();
	}

	public LoginResponse(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
    
}
