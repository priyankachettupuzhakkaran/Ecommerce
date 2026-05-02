package com.example.demo.dto;

public class ProductResponse {
	private long id;
	private Long product;
	private String productName;
	private double price;
	private int quantity;
	public ProductResponse() {
		super();
	}
	public ProductResponse(long id, Long product, String productName, double price, int quantity) {
		super();
		this.id = id;
		this.product = product;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	public long getId() {
		return id;
	}
	public Long getProduct() {
		return product;
	}
	public String getProductName() {
		return productName;
	}
	public double getPrice() {
		return price;
	}
	public int getQuantity() {
		return quantity;
	}
	
}
