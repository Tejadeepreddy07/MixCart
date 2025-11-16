package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RegistrationRequest;
import com.example.demo.dto.RegistrationResponse;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.entity.UserDetails;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserDetailsRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserRegistrationServiceImplemation implements UserRegistratioService {
	RoleRepository roleRepository;
	UserRepository userRepository;
	UserDetailsRepository userDetailsRepository;
	BCryptPasswordEncoder passwordEncoder;
	
	
	@Autowired
	public UserRegistrationServiceImplemation(RoleRepository roleRepository, UserRepository userRepository,
			UserDetailsRepository userDetailsRepository) {
		this.roleRepository = roleRepository;
		this.userRepository = userRepository;
		this.userDetailsRepository = userDetailsRepository;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}


	@Override
	public RegistrationResponse registerUser(RegistrationRequest request) {
		// TODO Auto-generated method stub
		
		if(userRepository.existsByUseremail(request.getEmail())||userDetailsRepository.existsByname(request.getName())) {
			return new RegistrationResponse("Username or email already exists", null);
		}
		Role role=roleRepository.findById(2).orElse(null);
		
		User user=new User();
		user.setUseremail(request.getEmail());
	    user.setPassword(passwordEncoder.encode(request.getPassword()));
	    user.setRole(role);
	    userRepository.save(user);
	    
	    UserDetails details = new UserDetails();
        details.setUser(user);
        details.setName(request.getName());
        details.setAddress(request.getAddress());
        details.setContactnumber(request.getContactNumber());
        userDetailsRepository.save(details);

        return new RegistrationResponse("User registered successfully", new Object() {
            public int id = user.getUserid();
            public String username = details.getName();
            public String email = user.getUseremail();
            public String role = user.getRole().getRolename();
        });
	}

}
