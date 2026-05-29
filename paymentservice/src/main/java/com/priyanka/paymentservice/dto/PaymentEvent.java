package com.priyanka.paymentservice.dto;

public class PaymentEvent {
	private String orderId;
	private String paymentIntentId;
	private String status;
	public PaymentEvent() {
		super();
	}
	public PaymentEvent(String orderId, String paymentIntentId, String status) {
		super();
		this.orderId = orderId;
		this.paymentIntentId = paymentIntentId;
		this.status = status;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getPaymentIntentId() {
		return paymentIntentId;
	}
	public void setPaymentIntentId(String paymentIntentId) {
		this.paymentIntentId = paymentIntentId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
