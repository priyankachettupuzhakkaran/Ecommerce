package com.example.demo.dto;

public class ProductRequest {
	private Long product;
	private String productName;
	private double price;
	private int quantity;
	public ProductRequest() {
		super();
	}
	public ProductRequest(Long product, String productName, double price, int quantity) {
		super();
		this.product = product;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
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
