package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.AdminOrderList;
import com.example.demo.dto.OrderDetailsDTO;
import com.example.demo.entity.OrderStatusHistory;

public interface AdminOrderService {

	List<AdminOrderList> getAllOrder();

	OrderStatusHistory changeOrderStatus(int orderId, String newStatus);

}
