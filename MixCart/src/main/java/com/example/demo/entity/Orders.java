package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="order_id")
	int orderid;
	
	@ManyToOne
	@JoinColumn(name="user_id",referencedColumnName = "user_id")
	User user;
	
	@Column(name="total_amount",nullable = false)
	double totalamount;
	
	@Column(name="shipping_address")
	String shippingaddress;
	
	@Column(name="created_at")
	LocalDateTime createdAt=LocalDateTime.now();

	public Orders() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Orders(int orderid, User user, double totalamount, String shippingaddress, LocalDateTime createdAt) {
		super();
		this.orderid = orderid;
		this.user = user;
		this.totalamount = totalamount;
		this.shippingaddress = shippingaddress;
		this.createdAt = createdAt;
	}

	public Orders(User user, double totalamount, String shippingaddress, LocalDateTime createdAt) {
		super();
		this.user = user;
		this.totalamount = totalamount;
		this.shippingaddress = shippingaddress;
		this.createdAt = createdAt;
	}

	public int getOrderid() {
		return orderid;
	}

	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public double getTotalamount() {
		return totalamount;
	}

	public void setTotalamount(double totalamount) {
		this.totalamount = totalamount;
	}

	public String getShippingaddress() {
		return shippingaddress;
	}

	public void setShippingaddress(String shippingaddress) {
		this.shippingaddress = shippingaddress;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
}
