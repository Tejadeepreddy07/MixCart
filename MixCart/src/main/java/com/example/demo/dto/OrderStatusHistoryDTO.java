package com.example.demo.dto;

import java.time.LocalDateTime;

public class OrderStatusHistoryDTO {
    private String status;
    private LocalDateTime updatedAt;
    // constructor + getters/setters
	public OrderStatusHistoryDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderStatusHistoryDTO(String status, LocalDateTime updatedAt) {
		super();
		this.status = status;
		this.updatedAt = updatedAt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
    
}