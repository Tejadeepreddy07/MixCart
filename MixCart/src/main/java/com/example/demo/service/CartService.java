package com.example.demo.service;

import com.example.demo.dto.CartResponseDTO;

import jakarta.servlet.http.HttpServletRequest;

public interface CartService {

	public CartResponseDTO getCartItem(HttpServletRequest request);

	public CartResponseDTO addCartItem(HttpServletRequest request, int id);

	CartResponseDTO updateCartItem(HttpServletRequest request, int productId, int quantity);

	CartResponseDTO removeCartItem(HttpServletRequest request, int productId);

	CartResponseDTO clearCart(HttpServletRequest request);
}
