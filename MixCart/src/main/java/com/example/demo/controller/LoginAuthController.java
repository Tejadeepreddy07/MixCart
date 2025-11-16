package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.LogoutResponse;
import com.example.demo.dto.ResetPasswordDTO;
import com.example.demo.dto.UserInformationDTO;
import com.example.demo.dto.UserProfileDTO;
import com.example.demo.service.LoginAuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true") 
public class LoginAuthController {

	 @Autowired
	 private LoginAuthService loginAuthService;
	 
	 @PostMapping("/login")
	    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest,
	                                                   HttpServletResponse response) {
	        LoginResponse loginResponse = loginAuthService.userAuthenicate(loginRequest, response);
	        return ResponseEntity.ok(loginResponse);
	    }
	 
	 
	 @PostMapping("/logout")
	 public ResponseEntity<LogoutResponse> logoutUser(HttpServletRequest request,HttpServletResponse response){
		 return ResponseEntity.ok(loginAuthService.logoutUser(request,response));
	 }
	 
	 @GetMapping("/user/profile")
	    public ResponseEntity<UserInformationDTO> userprofile(HttpServletRequest request){
	    	return ResponseEntity.ok(loginAuthService.userprofile(request));
	    }
	 
	 @PutMapping("/user/update")
	    public ResponseEntity<UserInformationDTO> userprofileupdate(@RequestBody UserProfileDTO userProfileDTO ,HttpServletRequest request){
	    	return ResponseEntity.ok(loginAuthService.userprofileupdate(userProfileDTO ,request));
	    }
	 
	 @PutMapping("/user/reset")
	    public ResponseEntity<UserInformationDTO> resetUserPassword(@RequestBody ResetPasswordDTO resetPasswordDTO, HttpServletRequest request){
	    	return ResponseEntity.ok(loginAuthService.resetUserPassword(resetPasswordDTO,request));
	    }
}
