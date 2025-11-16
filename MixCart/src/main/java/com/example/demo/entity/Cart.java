package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="carts")
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="cart_id")
	int cartid;
	@OneToOne
	@JoinColumn(name="user_id",referencedColumnName = "user_id")
	User user;
	@Column(name="created_at")
	LocalDateTime createdAt=LocalDateTime.now();
	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Cart(int cartid, User user, LocalDateTime createdAt) {
		super();
		this.cartid = cartid;
		this.user = user;
		this.createdAt = createdAt;
	}
	public Cart(User user, LocalDateTime createdAt) {
		super();
		this.user = user;
		this.createdAt = createdAt;
	}
	public int getCartid() {
		return cartid;
	}
	public void setCartid(int cartid) {
		this.cartid = cartid;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
}
