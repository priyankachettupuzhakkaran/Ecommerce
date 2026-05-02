package com.example.demo.dto;

import java.util.List;

public class OrderRequest {
	private long orderedBy;
	private String orderedUsername;
	private String status;
	private double totalAmount;
	private List<ProductRequest> products;
	public OrderRequest() {
		super();
	}
	public OrderRequest(long orderdBy, String orderedUsername, String status, double totalAmount, List<ProductRequest> products) {
		super();
		this.orderedBy = orderdBy;
		this.orderedUsername = orderedUsername;
		this.status = status;
		this.totalAmount = totalAmount;
		this.products = products;
	}
	public long getOrderedBy() {
		return orderedBy;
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
	public List<ProductRequest> getProducts() {
		return products;
	}
	
	

}
