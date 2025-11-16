package com.example.demo.dto;

public class PaymentVerificationResponseDTO {
    private String message;
    private boolean verified;
    private String paymentId;
    private String orderId;

    public PaymentVerificationResponseDTO() {}

    public PaymentVerificationResponseDTO(String message, boolean verified, String paymentId, String orderId) {
        this.message = message;
        this.verified = verified;
        this.paymentId = paymentId;
        this.orderId = orderId;
    }

    // Getters & Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}
