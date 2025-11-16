package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Orders;
import com.example.demo.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

	Payment findByRazorpayOrderId(String orderId);


	Payment findByorder(Orders o);
	// PaymentRepository (if payments determine completed)
	@Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = :status")
	Double sumPaymentsByStatus(@Param("status") com.example.demo.entity.PaymentStatus status);

	@Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = com.example.demo.entity.PaymentStatus.Completed")
	Long sumCompletedPayments();


}
