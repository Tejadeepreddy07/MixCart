// src/main/java/com/example/demo/dto/AdminDashboardDTO.java
package com.example.demo.dto;

import java.util.List;
public record AdminDashboardDTO(
    AdminSummaryDTO summary,
    List<MonthlyChartPoint> monthly
) {}
