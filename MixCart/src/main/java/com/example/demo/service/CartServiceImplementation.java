package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartItemDTO;
import com.example.demo.dto.CartResponseDTO;
import com.example.demo.dto.ProductRespone;
import com.example.demo.entity.Cart;
import com.example.demo.entity.CartItems;
import com.example.demo.entity.Product;
import com.example.demo.entity.ProductImage;
import com.example.demo.entity.User;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductImageRepository;
import com.example.demo.repository.ProductRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class CartServiceImplementation implements CartService {

	CartRepository cartRepository;
	CartItemRepository cartItemRepository;
	ProductImageRepository productImageRepository;
	ProductRepository productRepository;

	@Autowired
	public CartServiceImplementation(CartRepository cartRepository, CartItemRepository cartItemRepository,
			ProductImageRepository productImageRepository, ProductRepository productRepository) {
		super();
		this.cartRepository = cartRepository;
		this.cartItemRepository = cartItemRepository;
		this.productImageRepository = productImageRepository;
		this.productRepository = productRepository;
	}

	@Override
	public CartResponseDTO getCartItem(HttpServletRequest request) {
		User user = (User) request.getAttribute("authenticatedUser");
		if (user == null)
			return new CartResponseDTO("Unauthorized User", 0, null, 0);

		Cart cart = cartRepository.findByUser(user);
		if (cart == null)
			return new CartResponseDTO("Cart not found", 0, null, 0);

		return buildCartResponse(cart, "Cart fetched successfully");
	}

	@Override
	public CartResponseDTO addCartItem(HttpServletRequest request, int productId) {
		User user = (User) request.getAttribute("authenticatedUser");
		if (user == null)
			return new CartResponseDTO("Unauthorized User", 0, null, 0);

		Cart cart = cartRepository.findByUser(user);
		if (cart == null) {
			cart = new Cart();
	        cart.setUser(user);
	        cartRepository.save(cart);
		}

		Product product = productRepository.findById(productId).orElse(null);
		if (product == null)
			return new CartResponseDTO("Product not found", 0, null, 0);

		CartItems existingItem = cartItemRepository.findByCartAndProduct(cart, product);
		if (existingItem != null) {
			if (existingItem.getQuantity() < product.getStock()) {
				existingItem.setQuantity(existingItem.getQuantity() + 1);
				cartItemRepository.save(existingItem);
			} else {
				return new CartResponseDTO("Not enough stock available", cart.getCartid(), null, 0);
			}
		} else {
			CartItems newItem = new CartItems(cart, product, 1);
			cartItemRepository.save(newItem);
		}

		return buildCartResponse(cart, "Product added to cart successfully");
	}

	@Override
	public CartResponseDTO updateCartItem(HttpServletRequest request, int productId, int quantity) {
		User user = (User) request.getAttribute("authenticatedUser");
		if (user == null)
			return new CartResponseDTO("Unauthorized User", 0, null, 0);

		if (quantity < 0)
			return new CartResponseDTO("Quantity cannot be negative", 0, null, 0);

		Cart cart = cartRepository.findByUser(user);
		if (cart == null)
			return new CartResponseDTO("Cart not found", 0, null, 0);

		Product product = productRepository.findById(productId).orElse(null);
		if (product == null)
			return new CartResponseDTO("Product not found", 0, null, 0);

		CartItems existingItem = cartItemRepository.findByCartAndProduct(cart, product);
		if (existingItem == null)
			return new CartResponseDTO("Product not found in cart", cart.getCartid(), null, 0);

		if (quantity == 0) {
			cartItemRepository.delete(existingItem);
			return buildCartResponse(cart, "Product removed from cart");
		}

		if (quantity > product.getStock())
			return new CartResponseDTO("Not enough stock available", cart.getCartid(), null, 0);

		existingItem.setQuantity(quantity);
		cartItemRepository.save(existingItem);

		return buildCartResponse(cart, "Product quantity updated successfully");
	}

	@Override
	public CartResponseDTO removeCartItem(HttpServletRequest request, int productId) {
		User user = (User) request.getAttribute("authenticatedUser");
		if (user == null)
			return new CartResponseDTO("Unauthorized User", 0, null, 0);

		Cart cart = cartRepository.findByUser(user);
		if (cart == null)
			return new CartResponseDTO("Cart not found", 0, null, 0);

		Product product = productRepository.findById(productId).orElse(null);
		if (product == null)
			return new CartResponseDTO("Product not found", 0, null, 0);

		CartItems existingItem = cartItemRepository.findByCartAndProduct(cart, product);
		if (existingItem == null)
			return new CartResponseDTO("Product not found in cart", cart.getCartid(), null, 0);

		if (existingItem.getQuantity() > 1) {
			existingItem.setQuantity(existingItem.getQuantity() - 1);
			cartItemRepository.save(existingItem);
		} else {
			cartItemRepository.delete(existingItem);
		}

		return buildCartResponse(cart, "Product removed from cart successfully");
	}

	@Override
	public CartResponseDTO clearCart(HttpServletRequest request) {
		User user = (User) request.getAttribute("authenticatedUser");
		if (user == null)
			return new CartResponseDTO("Unauthorized User", 0, null, 0);

		Cart cart = cartRepository.findByUser(user);
		if (cart == null)
			return new CartResponseDTO("Cart not found", 0, null, 0);

		List<CartItems> cartItems = cartItemRepository.findByCart_User(user);
		if (cartItems.isEmpty())
			return new CartResponseDTO("Cart is already empty", cart.getCartid(), new ArrayList<>(), 0);

		cartItemRepository.deleteAll(cartItems);

		return new CartResponseDTO("Cart cleared successfully", cart.getCartid(), new ArrayList<>(), 0);
	}

	private CartResponseDTO buildCartResponse(Cart cart, String message) {
		List<CartItems> cartItems = cartItemRepository.findByCart_User(cart.getUser());
		List<CartItemDTO> itemDTOs = new ArrayList<>();
		double grandTotal = 0.0;

		for (CartItems item : cartItems) {
			List<ProductImage> prodImages = productImageRepository
					.findByProduct_productid(item.getProduct().getProductid());
			List<String> imageUrls = new ArrayList<>();
			for (ProductImage img : prodImages) {
				imageUrls.add(img.getImageurl());
			}

			double totalPrice = item.getProduct().getPrice() * item.getQuantity();
			grandTotal += totalPrice;

			CartItemDTO dto = new CartItemDTO(item.getProduct().getProductid(), item.getProduct().getName(),
					item.getProduct().getDescription(), imageUrls, item.getProduct().getPrice(), item.getQuantity());
			itemDTOs.add(dto);
		}

		return new CartResponseDTO(message, cart.getCartid(), itemDTOs, grandTotal);
	}
}
