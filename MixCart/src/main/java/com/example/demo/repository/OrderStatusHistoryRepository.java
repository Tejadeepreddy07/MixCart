package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.OrderStatusHistory;
import com.example.demo.entity.Orders;


public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory, Integer> {
//    List<OrderStatusHistory> findByOrder(Orders order);

	OrderStatusHistory findByorder(Orders order);

	List<OrderStatusHistory> findAllByorder(Orders order);
	
//	OrderStatusHistory findByorder(Orders order);
}
