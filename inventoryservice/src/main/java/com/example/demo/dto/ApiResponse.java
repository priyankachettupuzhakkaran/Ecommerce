package com.example.demo.dto;

public class ApiResponse<T> {
	private String message;
	private T data;
	public ApiResponse() {
		super();
	}
	public ApiResponse(String message, T data) {
		super();
		this.message = message;
		this.data = data;
	}
	public String getMessage() {
		return message;
	}
	public T getData() {
		return data;
	}
	

}
