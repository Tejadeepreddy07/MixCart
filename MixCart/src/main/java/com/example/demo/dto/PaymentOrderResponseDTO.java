package com.example.demo.dto;

public class PaymentOrderResponseDTO {
    private String message;
    private String razorpayOrderId;
    private double amount;
    private String currency;
    private String key;
    private int orderId;
    private String name;
    private String email;
    private String contact;

    public PaymentOrderResponseDTO() {}

    public PaymentOrderResponseDTO(String message, String razorpayOrderId, double amount, String currency,
                                   String key, int orderId, String name, String email, String contact) {
        this.message = message;
        this.razorpayOrderId = razorpayOrderId;
        this.amount = amount;
        this.currency = currency;
        this.key = key;
        this.orderId = orderId;
        this.name = name;
        this.email = email;
        this.contact = contact;
    }

    // Getters & Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getRazorpayOrderId() { return razorpayOrderId; }
    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}
