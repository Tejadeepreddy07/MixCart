package com.example.demo.dto;

import java.time.LocalDateTime;

public class OrderSuccessDTO {

	private int orderId;
    private String orderrecptid;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private String orderStatus;
    private LocalDateTime orderedAt;
	public OrderSuccessDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderSuccessDTO(int orderId, String orderrecptid, double amount, String paymentMethod, String paymentStatus,
			String orderStatus, LocalDateTime orderedAt) {
		super();
		this.orderId = orderId;
		this.orderrecptid = orderrecptid;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.paymentStatus = paymentStatus;
		this.orderStatus = orderStatus;
		this.orderedAt = orderedAt;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getOrderrecptid() {
		return orderrecptid;
	}
	public void setOrderrecptid(String orderrecptid) {
		this.orderrecptid = orderrecptid;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public LocalDateTime getOrderedAt() {
		return orderedAt;
	}
	public void setOrderedAt(LocalDateTime orderedAt) {
		this.orderedAt = orderedAt;
	}
    
}
