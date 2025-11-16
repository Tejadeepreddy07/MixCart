package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.RegistrationRequest;
import com.example.demo.dto.RegistrationResponse;


public interface UserRegistratioService {

	 RegistrationResponse registerUser(RegistrationRequest request);
}
