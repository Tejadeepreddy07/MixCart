package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RegistrationRequest;
import com.example.demo.dto.RegistrationResponse;
import com.example.demo.dto.UserInformationDTO;
import com.example.demo.service.UserRegistratioService;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173") 
public class UserController {

	 @Autowired
	    private UserRegistratioService registrationService;

	    @PostMapping("/register")
	    public RegistrationResponse registerUser(@RequestBody RegistrationRequest request) {
	        return registrationService.registerUser(request);
	    }
	    
	    
}
