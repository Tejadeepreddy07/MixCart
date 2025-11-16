package com.example.demo.dto;

public class DashboardStatsDTO {
    private long users;
    private long products;
    private long orders;
    private long revenue;

    public DashboardStatsDTO(long users, long products, long orders, long revenue) {
        this.users = users;
        this.products = products;
        this.orders = orders;
        this.revenue = revenue;
    }

    public long getUsers() { return users; }
    public long getProducts() { return products; }
    public long getOrders() { return orders; }
    public long getRevenue() { return revenue; }
}
