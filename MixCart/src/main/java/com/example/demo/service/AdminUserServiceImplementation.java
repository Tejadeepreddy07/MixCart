package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserProfileDTO;
import com.example.demo.entity.User;
import com.example.demo.entity.UserDetails;
import com.example.demo.repository.UserDetailsRepository;
import com.example.demo.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class AdminUserServiceImplementation implements AdminUserService{
	
	UserRepository userRepository;
	UserDetailsRepository detailsRepository;
	
	@Autowired
	public AdminUserServiceImplementation(UserRepository userRepository, UserDetailsRepository detailsRepository) {
		super();
		this.userRepository = userRepository;
		this.detailsRepository = detailsRepository;
	}


	@Override
	public List<UserProfileDTO> getAlluser() {
		
		List<User> users = userRepository.findAll();
		List<UserProfileDTO> dtos = new ArrayList<>();
		for (User u : users) {
//		Integer id = null;
		String name = null;
		String email = null;
		String number=null;
		String roleName = null;
		String address=null;

		if(u.getUseremail()!=null) {
			email=u.getUseremail();
		}
		
		UserDetails detail= detailsRepository.findByuser(u);
		
		
		if(detail.getName()!=null) {
			name=detail.getName();
		}
		
		if(detail.getAddress()!=null) {
			address=detail.getAddress();
		}
		if(detail.getContactnumber()!=null) {
			number=detail.getContactnumber();
		}
		if (u.getRole() != null) {
		roleName = u.getRole().getRolename();
		}


		dtos.add(new UserProfileDTO(name,address,number,email,roleName));
		}
		return dtos;
	}

}
