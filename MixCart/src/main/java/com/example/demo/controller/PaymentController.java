package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PaymentOrderResponseDTO;
import com.example.demo.dto.PaymentVerificationResponseDTO;
import com.example.demo.service.OrderService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class PaymentController {

    @Autowired private OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<PaymentOrderResponseDTO> createPayment(HttpServletRequest request) throws Exception {
        return ResponseEntity.ok(orderService.createRazorpayOrder(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<PaymentVerificationResponseDTO> verifyPayment(
            @RequestParam String razorpayOrderId,
            @RequestParam String razorpayPaymentId,
            @RequestParam String razorpaySignature) {
        return ResponseEntity.ok(orderService.verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature));
    }
}
