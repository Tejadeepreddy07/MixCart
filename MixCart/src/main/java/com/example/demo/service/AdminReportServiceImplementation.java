package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AdminDashboardDTO;
import com.example.demo.dto.AdminSummaryDTO;
import com.example.demo.dto.MonthlyChartPoint;
import com.example.demo.entity.OrderStatusHistory;
import com.example.demo.entity.Orders;
import com.example.demo.entity.Payment;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.OrderStatusHistoryRepository;
import com.example.demo.repository.PaymentRepository;

import jakarta.transaction.Transactional;

@Service
public class AdminReportServiceImplementation implements AdminReportService {

	private final OrderRepository ordersRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final OrderStatusHistoryRepository orderStatusHistoryRepository;

    @Autowired
    public AdminReportServiceImplementation(OrderRepository ordersRepository,
                                     OrderItemRepository orderItemRepository,
                                     PaymentRepository paymentRepository,
                                     OrderStatusHistoryRepository orderStatusHistoryRepository) {
        this.ordersRepository = ordersRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentRepository = paymentRepository;
        this.orderStatusHistoryRepository = orderStatusHistoryRepository;
    }

    @Override
    @Transactional
    public AdminDashboardDTO getDashboard(int year) {
        // summary
        long totalOrders = ordersRepository.count();
        // Count statuses: use OrderStatusHistory latest entry per order
        long pendingOrders = 0, completedOrders = 0;
        double totalRevenue = 0.0;

        List<Orders> allOrders = ordersRepository.findAll();
        for (Orders o : allOrders) {
            OrderStatusHistory h = orderStatusHistoryRepository.findByorder(o); // your existing method
            if (h != null && h.getStatus() != null) {
                if (h.getStatus().name().equalsIgnoreCase("COMPLETED") || h.getStatus().name().equalsIgnoreCase("DELIVERED")) {
                    completedOrders++;
                } else if (h.getStatus().name().equalsIgnoreCase("PENDING")) {
                    pendingOrders++;
                } else {
                    // treat other as pending for summary
                }
            }
            // revenue from Payments (Completed)
            Payment p = paymentRepository.findByorder(o);
            if (p != null && p.getStatus() != null
                    && p.getStatus().name().equalsIgnoreCase("Completed")) {
                totalRevenue += p.getAmount();
            }
        }

        // monthly chart for given year (1..12)
        List<MonthlyChartPoint> monthly = new ArrayList<>();
        for (int m = 1; m <= 12; m++) {
            LocalDateTime start = LocalDateTime.of(year, m, 1, 0, 0);
            LocalDateTime end = start.plusMonths(1);
            List<Orders> monthOrders = ordersRepository.findOrdersBetween(start, end);
            double monthRevenue = 0.0;
            for (Orders mo : monthOrders) {
                Payment mp = paymentRepository.findByorder(mo);
                if (mp != null && mp.getStatus() == com.example.demo.entity.PaymentStatus.Completed) {
                    monthRevenue += mp.getAmount();
                }
            }
            monthly.add(new MonthlyChartPoint(m, monthRevenue));
        }

        AdminSummaryDTO summary = new AdminSummaryDTO(totalOrders, pendingOrders, completedOrders, totalRevenue);
        return new AdminDashboardDTO(summary, monthly);
    }
}
