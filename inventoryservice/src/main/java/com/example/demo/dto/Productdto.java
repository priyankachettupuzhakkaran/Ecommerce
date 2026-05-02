package com.example.demo.dto;

public class Productdto {
	private String name;
	private String description;
	private long category;
	private double price;
	private int stockQuantity;
	public Productdto() {
		super();
	}
	public Productdto(String name, String description, long category, double price, int stockQuantity) {
		super();
		this.name = name;
		this.description = description;
		this.category = category;
		this.price = price;
		this.stockQuantity = stockQuantity;
	}
	public String getName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
	public long getCategory() {
		return category;
	}
	public double getPrice() {
		return price;
	}
	public int getStockQuantity() {
		return stockQuantity;
	}
	

}
