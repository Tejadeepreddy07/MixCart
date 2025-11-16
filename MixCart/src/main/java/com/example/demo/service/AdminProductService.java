package com.example.demo.service;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductRespone;
import com.example.demo.entity.Product;
import com.example.demo.security.AdminSecurity;

import jakarta.servlet.http.HttpServletRequest;

public interface AdminProductService {

	public ProductRespone addproduct(ProductRequest productRequest, HttpServletRequest request);

	public ProductRespone updateproduct(ProductRequest productRequest, int productId, HttpServletRequest request);

	public ProductRespone deleteproduct(int productId, HttpServletRequest request);

	ProductRespone getProducts(String categoryname, HttpServletRequest request);

	List<Product> getProductBycategory(String categoryname);

	public ProductRespone getProductsbyid(int id, HttpServletRequest request);
}
