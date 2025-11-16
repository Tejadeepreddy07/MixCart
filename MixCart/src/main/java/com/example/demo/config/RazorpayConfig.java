package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.secret_key}")
    private String secretKey;

    public String getKeyId() {
        return keyId;
    }

    public String getSecretKey() {
        return secretKey;
    }
}
