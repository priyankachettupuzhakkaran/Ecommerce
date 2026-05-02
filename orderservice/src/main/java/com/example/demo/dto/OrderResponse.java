package com.example.demo.dto;

import java.util.List;

public class OrderResponse {
	private long id;
	private String orderedUsername;
	private String status;
	private double totalAmount;
	private List<ProductResponse> products;
	public OrderResponse() {
		super();
	}
	public OrderResponse(long id, String orderedUsername, String status, double totalAmount, List<ProductResponse> products) {
		super();
		this.id = id;
		this.orderedUsername = orderedUsername;
		this.status = status;
		this.totalAmount = totalAmount;
		this.products = products;
	}
	public long getId() {
		return id;
	}
	public String getOrderedUsername() {
		return orderedUsername;
	}
	public String getStatus() {
		return status;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setOrderedUsername(String orderedUsername) {
		this.orderedUsername = orderedUsername;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public List<ProductResponse> getProducts() {
		return products;
	}
	public void setProducts(List<ProductResponse> products) {
		this.products = products;
	}
	
	
	
}
