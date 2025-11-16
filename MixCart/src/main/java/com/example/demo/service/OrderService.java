package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.OrderDetailsDTO;
import com.example.demo.dto.OrderSuccessDTO;
import com.example.demo.dto.PaymentOrderResponseDTO;
import com.example.demo.dto.PaymentVerificationResponseDTO;
import com.example.demo.entity.User;

import jakarta.servlet.http.HttpServletRequest;

public interface OrderService {

	PaymentOrderResponseDTO createRazorpayOrder(HttpServletRequest request) throws Exception;

	PaymentVerificationResponseDTO verifyPayment(String orderId, String paymentId, String signature);

	public List<OrderSuccessDTO> getOrderSuccess(User user);

	OrderDetailsDTO getOrderDetails(int orderId, User user);

}
