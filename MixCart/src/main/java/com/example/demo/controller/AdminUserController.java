package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserProfileDTO;
import com.example.demo.security.AdminSecurity;
import com.example.demo.service.AdminUserService;
//import com.sun.tools.javac.util.List;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin/user")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class AdminUserController {

	AdminUserService adminUserService;
	
	@Autowired
	public AdminUserController(AdminUserService adminUserService) {
		super();
		this.adminUserService = adminUserService;
	}


	@GetMapping("/all")
	public ResponseEntity<?> getAllUser(HttpServletRequest request){
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminUserService.getAlluser());
	}
}
