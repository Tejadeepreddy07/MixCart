package com.example.demo.dto;
public class OrderItemDTO {
    private String productName;
    private int quantity;
    private double price;
    private String imageUrl;
    // constructor + getters/setters
	public OrderItemDTO(String productName, int quantity, double price, String imageUrl) {
		super();
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
		this.imageUrl = imageUrl;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public OrderItemDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}