package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {

	List<Orders> findByuser(User user);
	@Query("SELECT o FROM Orders o WHERE o.createdAt BETWEEN :start AND :end")
	List<Orders> findOrdersBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

	@Query("SELECT COUNT(o) FROM Orders o")
	long countAllOrders();
}
