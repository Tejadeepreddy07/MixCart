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
@Table(name="tokens")
public class Token {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="token_id")
	int tokenid;
	
	@ManyToOne
	@JoinColumn(name="user_id",referencedColumnName = "user_id")
	User user;
	
	@Column(name="jwt_token",nullable = false)
	String jwttoken;
	
	@Column(name="created_at",updatable = false)
	LocalDateTime createdAt=LocalDateTime.now();
	
	@Column(name="expires_at",nullable = false)
	LocalDateTime expiresAt;

	public Token() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Token(int tokenid, User user, String jwttoken, LocalDateTime createdAt, LocalDateTime expiresAt) {
		super();
		this.tokenid = tokenid;
		this.user = user;
		this.jwttoken = jwttoken;
		this.createdAt = createdAt;
		this.expiresAt = expiresAt;
	}

	public Token(User user, String jwttoken, LocalDateTime createdAt, LocalDateTime expiresAt) {
		super();
		this.user = user;
		this.jwttoken = jwttoken;
		this.createdAt = createdAt;
		this.expiresAt = expiresAt;
	}

	public int getTokenid() {
		return tokenid;
	}

	public void setTokenid(int tokenid) {
		this.tokenid = tokenid;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getJwttoken() {
		return jwttoken;
	}

	public void setJwttoken(String jwttoken) {
		this.jwttoken = jwttoken;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}
	
	
}
