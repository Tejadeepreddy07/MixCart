package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Cart;
import com.example.demo.entity.CartItems;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItems, Integer>{
	List<CartItems> findByCart_User(User user);

	CartItems findByCartAndProduct(Cart cart, Product product);
}
