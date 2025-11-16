package com.example.demo.dto;

import java.util.List;

public class CartResponseDTO {

	 private String message;
    private int cartId;
    private List<CartItemDTO> items;
    private double grandTotal;

    public CartResponseDTO(String message,int cartId, List<CartItemDTO> items, double grandTotal) {
        this.cartId = cartId;
        this.items = items;
        this.grandTotal = grandTotal;
        this.message=message;
    }

    // Getters and Setters
    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public List<CartItemDTO> getItems() { return items; }
    public void setItems(List<CartItemDTO> items) { this.items = items; }

    public double getGrandTotal() { return grandTotal; }
    public void setGrandTotal(double grandTotal) { this.grandTotal = grandTotal; }

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
    
}
