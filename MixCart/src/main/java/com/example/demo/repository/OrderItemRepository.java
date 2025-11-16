package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.OrderItems;
import com.example.demo.entity.Orders;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItems, Integer> {

	List<OrderItems> findByorder(Orders order);

}
