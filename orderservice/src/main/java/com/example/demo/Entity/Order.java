package com.example.demo.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	private long orderedBy;
	private String orderedUsername;
	private String status;
	private double totalAmount;
	@CreationTimestamp
	private LocalDateTime createdAt;
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	public Order() {
		super();
	}
	public Order(long orderedBy, String orderedUsername, String status, double totalAmount) {
		super();
		this.orderedBy = orderedBy;
		this.orderedUsername = orderedUsername;
		this.status = status;
		this.totalAmount = totalAmount;
	}
	public long getId() {
		return id;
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
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	
	public void setOrderedBy(long orderdBy) {
		this.orderedBy = orderdBy;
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
	
	
	

}
