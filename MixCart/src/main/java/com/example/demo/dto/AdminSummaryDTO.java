// src/main/java/com/example/demo/dto/AdminSummaryDTO.java
package com.example.demo.dto;

public record AdminSummaryDTO(
    long totalOrders,
    long pendingOrders,
    long completedOrders,
    double totalRevenue
) {}
