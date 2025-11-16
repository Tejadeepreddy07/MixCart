package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="productimages")
public class ProductImage {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="image_id")
	int imageId;
	
	@ManyToOne
	@JoinColumn(name = "product_id",referencedColumnName = "product_id")
	Product product;
	
	@Column(name="image_url",nullable = false)
	String imageurl;

	public ProductImage() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductImage(int imageId, Product product, String imageurl) {
		super();
		this.imageId = imageId;
		this.product = product;
		this.imageurl = imageurl;
	}

	public ProductImage(Product product, String imageurl) {
		super();
		this.product = product;
		this.imageurl = imageurl;
	}

	public int getImageId() {
		return imageId;
	}

	public void setImageId(int imageId) {
		this.imageId = imageId;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public String getImageurl() {
		return imageurl;
	}

	public void setImageurl(String imageurl) {
		this.imageurl = imageurl;
	}
	
	
}

