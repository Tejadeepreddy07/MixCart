package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductRespone;
import com.example.demo.security.AdminSecurity;
import com.example.demo.service.AdminProductService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin/product")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class AdminProductController {

	AdminProductService adminProductService;
	
	
	@Autowired
	public AdminProductController(AdminProductService adminProductService) {
		super();
		this.adminProductService = adminProductService;
	}


	@PostMapping("/add")
	public ResponseEntity<?> addProduct(@RequestBody ProductRequest productRequest,HttpServletRequest request){
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminProductService.addproduct(productRequest,request));
	}
	
	@PutMapping("/update/{productId}")
	public ResponseEntity<?> updateProduct(@RequestBody ProductRequest productRequest,@PathVariable int productId,HttpServletRequest request){
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminProductService.updateproduct(productRequest,productId,request));
	}
	
	@DeleteMapping("/delete/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable int productId,HttpServletRequest request){
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminProductService.deleteproduct(productId,request));
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getProduct(@RequestParam(required = false) String category
			,HttpServletRequest request) {
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminProductService.getProducts(category,request));
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getProduct(@PathVariable int id
			,HttpServletRequest request) {
		if(!AdminSecurity.isAdmin(request)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
		}
		return ResponseEntity.ok(adminProductService.getProductsbyid(id,request));
	} 
}
