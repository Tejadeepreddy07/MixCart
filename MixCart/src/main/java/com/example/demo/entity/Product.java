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
@Table(name="product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="product_id")
	int productid;
	
	@Column(name="name",nullable = false)
	String name;
	@Column(name="description",columnDefinition = "TEXT")
	String description;
	@Column(name="price",nullable = true)
	double price;
	@Column(name="stock",nullable = false)
	int stock;
	
	@ManyToOne
	@JoinColumn(name="category_id", referencedColumnName = "category_id")
	Categorie categorie;
	@Column(name="created_at",updatable = false)
	LocalDateTime createdAt=LocalDateTime.now();
	@Column(name="updated_at",nullable = false)
	LocalDateTime updatedAt=LocalDateTime.now();
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(int productid, String name, String description, double price, int stock, Categorie categorie,
			LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.productid = productid;
		this.name = name;
		this.description = description;
		this.price = price;
		this.stock = stock;
		this.categorie = categorie;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	public Product(String name, String description, double price, int stock, Categorie categorie,
			LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.stock = stock;
		this.categorie = categorie;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public Categorie getCategorie() {
		return categorie;
	}
	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
}

