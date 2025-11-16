package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.security.AdminSecurity;
import com.example.demo.service.AdminOrderService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin/order")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class AdminOrderController {

	
	AdminOrderService adminOrderService;

	@Autowired
	public AdminOrderController(AdminOrderService adminOrderService) {
		super();
		this.adminOrderService = adminOrderService;
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getAllOrder(HttpServletRequest request){
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminOrderService.getAllOrder());
	}
	
	@PutMapping("/status/{id}")
	public ResponseEntity<?> changeStatus(@PathVariable int id, @RequestParam String status, HttpServletRequest request) {
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminOrderService.changeOrderStatus(id, status));
	}
}
