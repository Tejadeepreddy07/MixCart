package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.ProductRespone;
import com.example.demo.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class ProductController {

	ProductService productService;

	@Autowired
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}
	
	@GetMapping
	public ResponseEntity<ProductRespone> getProduct(@RequestParam(required = false) String category
			,HttpServletRequest request) {
		ProductRespone productRespone=productService.getProducts(category,request);
		return ResponseEntity.ok(productRespone);
	}
	
}
