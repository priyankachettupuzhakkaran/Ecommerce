package com.priyanka.paymentservice.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
@Entity
public class Payment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	private String stripePaymentIntentId;
	private long orderId;
	private String status;
	private double amount;
	private String currency;
	private String clientSecret;
	@CreationTimestamp
	private LocalDateTime createdAt;
	public Payment() {
		super();
	}
	public Payment(String stripePaymentIntentId, long orderId, String status, double amount, String currency,
			String clientSecret) {
		super();
		this.stripePaymentIntentId = stripePaymentIntentId;
		this.orderId = orderId;
		this.status = status;
		this.amount = amount;
		this.currency = currency;
		this.clientSecret = clientSecret;
	}
	public long getId() {
		return id;
	}
	public String getStripePaymentIntentId() {
		return stripePaymentIntentId;
	}
	public long getOrderId() {
		return orderId;
	}
	public String getStatus() {
		return status;
	}
	public double getAmount() {
		return amount;
	}
	public String getCurrency() {
		return currency;
	}
	public String getClientSecret() {
		return clientSecret;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setStripePaymentIntentId(String stripePaymentIntentId) {
		this.stripePaymentIntentId = stripePaymentIntentId;
	}
	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public void setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	

}
