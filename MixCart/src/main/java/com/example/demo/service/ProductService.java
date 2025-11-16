package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductRespone;
import com.example.demo.entity.Product;

import jakarta.servlet.http.HttpServletRequest;

public interface ProductService {

	public ProductRespone getProducts(String categoryname,HttpServletRequest request);
	public List<Product> getProductBycategory(String categoryname);
	public List<String> getimageOfProduct(int  productid);
}
