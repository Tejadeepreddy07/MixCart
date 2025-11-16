package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orderstatushistory")
public class OrderStatusHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="status_id")
	int statusid;
	
	@ManyToOne
	@JoinColumn(name = "order_id", referencedColumnName = "order_id")
	Orders order;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status",nullable = false)
	OrderStatus status;
	
	@Column(name="updated_at")
	LocalDateTime updatedAt=LocalDateTime.now();

	public OrderStatusHistory() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OrderStatusHistory(int statusid, Orders order, OrderStatus status, LocalDateTime updatedAt) {
		super();
		this.statusid = statusid;
		this.order = order;
		this.status = status;
		this.updatedAt = updatedAt;
	}

	public OrderStatusHistory(Orders order, OrderStatus status, LocalDateTime updatedAt) {
		super();
		this.order = order;
		this.status = status;
		this.updatedAt = updatedAt;
	}

	public int getStatusid() {
		return statusid;
	}

	public void setStatusid(int statusid) {
		this.statusid = statusid;
	}

	public Orders getOrder() {
		return order;
	}

	public void setOrder(Orders order) {
		this.order = order;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public LocalDateTime getUpdatedAt() {
	    return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
	    this.updatedAt = updatedAt;
	}

	
}
