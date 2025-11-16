package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.OrderDetailsDTO;
import com.example.demo.dto.OrderSuccessDTO;
import com.example.demo.entity.User;
import com.example.demo.service.OrderService;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/order")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class OrderController {

	@Autowired OrderService orderService;
	
	
	@GetMapping("/success")
	public ResponseEntity<List<OrderSuccessDTO>> getOrderSuccess(HttpServletRequest request){
		User user = (User) request.getAttribute("authenticatedUser");
		return ResponseEntity.ok(orderService.getOrderSuccess(user));
	}
	
	@GetMapping("/details/{orderId}")
	public ResponseEntity<OrderDetailsDTO> getOrderDetails(@PathVariable int orderId, HttpServletRequest request) {
	    User user = (User) request.getAttribute("authenticatedUser");
	    return ResponseEntity.ok(orderService.getOrderDetails(orderId, user));
	}

}
