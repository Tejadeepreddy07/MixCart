package com.example.demo.dto;

import java.util.List;

public class AdminOrderList {

	private int orderId;
	private String UserName;
	private OrderSuccessDTO payment;
    private List<OrderItemDTO> items;
    private OrderStatusHistoryDTO orderstatusHistory;
    // constructor + getters/setters
	public AdminOrderList(int orderId, String userName, OrderSuccessDTO payment, List<OrderItemDTO> items,
			OrderStatusHistoryDTO orderstatusHistory) {
		super();
		this.orderId = orderId;
		UserName = userName;
		this.payment = payment;
		this.items = items;
		this.orderstatusHistory = orderstatusHistory;
	}
	public AdminOrderList(String userName, OrderSuccessDTO payment, List<OrderItemDTO> items,
			OrderStatusHistoryDTO orderstatusHistory) {
		super();
		UserName = userName;
		this.payment = payment;
		this.items = items;
		this.orderstatusHistory = orderstatusHistory;
	}
	public AdminOrderList() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getUserName() {
		return UserName;
	}
	public void setUserName(String userName) {
		UserName = userName;
	}
	public OrderSuccessDTO getPayment() {
		return payment;
	}
	public void setPayment(OrderSuccessDTO payment) {
		this.payment = payment;
	}
	public List<OrderItemDTO> getItems() {
		return items;
	}
	public void setItems(List<OrderItemDTO> items) {
		this.items = items;
	}
	public OrderStatusHistoryDTO getOrderstatusHistory() {
		return orderstatusHistory;
	}
	public void setOrderstatusHistory(OrderStatusHistoryDTO orderstatusHistory) {
		this.orderstatusHistory = orderstatusHistory;
	}
	
}
