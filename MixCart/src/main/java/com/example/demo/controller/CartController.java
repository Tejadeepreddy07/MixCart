package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CartResponseDTO;
import com.example.demo.service.CartService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CartController {


	CartService cartService;
	@Autowired
	public CartController(CartService cartService) {
		super();
		this.cartService = cartService;
	}

	@GetMapping("/items")
	public ResponseEntity<CartResponseDTO> getCart(HttpServletRequest request) {
		CartResponseDTO cartDTO = cartService.getCartItem(request);
		return ResponseEntity.ok(cartDTO);
	}

	@PostMapping("/add/{productId}")
	public ResponseEntity<CartResponseDTO> addtocart(@PathVariable int productId, HttpServletRequest request) {
		CartResponseDTO cartDTO = cartService.addCartItem(request, productId);
		return ResponseEntity.ok(cartDTO);
	}

	@PutMapping("/update/{productId}/{quantity}")
	public ResponseEntity<CartResponseDTO> updateCartItem(HttpServletRequest request, @PathVariable int productId,
			@PathVariable int quantity) {
		CartResponseDTO cartDTO = cartService.updateCartItem(request, productId, quantity);
		return ResponseEntity.ok(cartDTO);
	}

	@DeleteMapping("/remove/{productId}")
	public ResponseEntity<CartResponseDTO> removeFromCart(HttpServletRequest request, @PathVariable int productId) {
		CartResponseDTO cartDTO = cartService.removeCartItem(request, productId);
		return ResponseEntity.ok(cartDTO);
	}

	@DeleteMapping("/clear")
	public ResponseEntity<CartResponseDTO> clearCart(HttpServletRequest request) {
		CartResponseDTO cartDTO = cartService.clearCart(request);
		return ResponseEntity.ok(cartDTO);
	}
}
