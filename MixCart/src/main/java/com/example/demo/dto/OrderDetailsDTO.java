package com.example.demo.dto;

import java.util.List;

public class OrderDetailsDTO {
    private int orderId;
    private List<OrderItemDTO> items;
    private List<OrderStatusHistoryDTO> statusHistory;
    // constructor + getters/setters
	public OrderDetailsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderDetailsDTO(int orderId, List<OrderItemDTO> items, List<OrderStatusHistoryDTO> statusHistory) {
		super();
		this.orderId = orderId;
		this.items = items;
		this.statusHistory = statusHistory;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public List<OrderItemDTO> getItems() {
		return items;
	}
	public void setItems(List<OrderItemDTO> items) {
		this.items = items;
	}
	public List<OrderStatusHistoryDTO> getStatusHistory() {
		return statusHistory;
	}
	public void setStatusHistory(List<OrderStatusHistoryDTO> statusHistory) {
		this.statusHistory = statusHistory;
	}
    
    
}