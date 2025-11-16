package com.example.demo.service;

import java.util.Optional;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.LogoutResponse;
import com.example.demo.dto.ResetPasswordDTO;
import com.example.demo.dto.UserInformationDTO;
import com.example.demo.dto.UserProfileDTO;
import com.example.demo.entity.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface LoginAuthService {

	public LoginResponse userAuthenicate(LoginRequest loginRequest, HttpServletResponse response);
	public String generateToken(User user);
	public Optional<User> extractUsername(String token);
	public boolean validateToken(String token);
	public LogoutResponse logoutUser(HttpServletRequest request, HttpServletResponse response);
	public UserInformationDTO userprofile(HttpServletRequest request);
	public UserInformationDTO userprofileupdate(UserProfileDTO userProfileDTO, HttpServletRequest request);
	UserInformationDTO resetUserPassword(ResetPasswordDTO resetPasswordDTO, HttpServletRequest request);
}
