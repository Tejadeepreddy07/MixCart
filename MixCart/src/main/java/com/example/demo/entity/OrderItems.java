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
@Table(name="orderitems")
public class OrderItems {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="order_item_id")
	int orderitemid;
	
	@ManyToOne
	@JoinColumn(name="order_id",referencedColumnName = "order_id")
	Orders order;
	
	@ManyToOne
	@JoinColumn(name="product_id",referencedColumnName = "product_id")
	Product product;
	
	@Column(name="quantity", nullable = false)
	int quantity;
	@Column(name="price",nullable = false)
	double price;
	public OrderItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderItems(int orderitemid, Orders order, Product product, int quantity, double price) {
		super();
		this.orderitemid = orderitemid;
		this.order = order;
		this.product = product;
		this.quantity = quantity;
		this.price = price;
	}
	public OrderItems(Orders order, Product product, int quantity, double price) {
		super();
		this.order = order;
		this.product = product;
		this.quantity = quantity;
		this.price = price;
	}
	public int getOrderitemid() {
		return orderitemid;
	}
	public void setOrderitemid(int orderitemid) {
		this.orderitemid = orderitemid;
	}
	public Orders getOrder() {
		return order;
	}
	public void setOrder(Orders order) {
		this.order = order;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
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
	
	
}
