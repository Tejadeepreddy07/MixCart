package com.example.demo.service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.LogoutResponse;
import com.example.demo.dto.ProductRespone;
import com.example.demo.dto.ResetPasswordDTO;
import com.example.demo.dto.UserInformationDTO;
import com.example.demo.dto.UserProfileDTO;
import com.example.demo.entity.Token;
//import com.example.demo.dto.RegistrationResponse;
import com.example.demo.entity.User;
import com.example.demo.entity.UserDetails;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.TokenRepository;
import com.example.demo.repository.UserDetailsRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.AuthenticationFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.*;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;

@Service
public class LoginAuthServiceImplementation implements LoginAuthService {

	private final String SECRET_KEY="ewujygfwelugiewufeiwufiw327tejwh3732$%T&^yr34";
	RoleRepository roleRepository;
	UserRepository userRepository;
	UserDetailsRepository userDetailsRepository;
	BCryptPasswordEncoder passwordEncoder;
	TokenRepository tokenRepository;
//	AuthenticationFilter authenicationFilter;
	
	@Autowired
	public LoginAuthServiceImplementation(RoleRepository roleRepository, UserRepository userRepository,
			UserDetailsRepository userDetailsRepository,
			TokenRepository tokenRepository) {
		super();
		this.roleRepository = roleRepository;
		this.userRepository = userRepository;
		this.userDetailsRepository = userDetailsRepository;
		this.passwordEncoder = new BCryptPasswordEncoder();
		this.tokenRepository = tokenRepository;
//		this.authenicationFilter = authenicationFilter;
	}

	@Override
	public LoginResponse userAuthenicate(LoginRequest loginRequest, HttpServletResponse response) {
		// TODO Auto-generated method stub
		User user=userRepository.findByuseremail(loginRequest.getEmail());
		if(user == null) {
			return new LoginResponse("Invalid email Id or password", null);
		}
		UserDetails details = userDetailsRepository.findByuser(user);
	    if (details == null) {
	        return new LoginResponse("User details not found", null);
	    }
		if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
			return new LoginResponse("Invalid email Id or password", null);
		}
		
		String token1 = generateToken(user);
		
		Token tokenEntity = new Token();
        tokenEntity.setUser(user);
        tokenEntity.setJwttoken(token1);
        tokenEntity.setCreatedAt(LocalDateTime.now());
        tokenEntity.setExpiresAt(LocalDateTime.now().plusHours(1)); // expires in 24 hours
//        tokenRepository.deleteAllByUser(user);
        tokenRepository.save(tokenEntity);
		
        Cookie cookie = new Cookie("jwtToken", token1);
		cookie.setHttpOnly(true);          // Protect from JavaScript access
		cookie.setSecure(false);           // Change to true in HTTPS
		cookie.setPath("/");               // Cookie is valid for entire domain
		cookie.setMaxAge(60 * 60 * 1);    // 1 hours validity
		response.addCookie(cookie);
		
		return new LoginResponse("Login successful", new Object() {
			public String role = user.getRole().getRolename();
			public String token=token1;
			public String name=details.getName();
		});
		
	}


	@Override
	public String generateToken(User user) {
		// TODO Auto-generated method stub
		Key key=Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
		return  Jwts.builder()
                .setSubject(user.getUseremail())
                .claim("role", user.getRole().getRolename()) // optional
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 1)) // 10 hours validity
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
	}

	 @Override
	    public Optional<User> extractUsername(String token) {
		 Optional<Token> tokenOptional = tokenRepository.findAllByJwttoken(token);
	        
	        if (tokenOptional.isPresent()) {
	            Token token2 = tokenOptional.get();
//	            get user by 
	            return Optional.of(token2.getUser());
	        }
	        
	        return Optional.empty();
	    }

	    // Validate token — including DB check
	    @Override
	    public boolean validateToken(String token) {
	        try {
	            Claims claims = extractAllClaims(token);
//	            getting token from webclicent ,postman,,,,,.....
	         
	            Date expiration = claims.getExpiration();
	            if (expiration.before(new Date())) {
	            		tokenRepository.deleteByjwttoken(token);
	                System.out.println("Token expired");
	                return false;
	            }

	            //Check if token exists in DB
	            Token tokenEntity = tokenRepository.findByJwttoken(token);
	            if (tokenEntity == null) {
	                System.out.println("Token not found in DB");
	                return false;
	            }

	            // Check if token is still valid (not manually expired)
	            if (tokenEntity.getExpiresAt() != null &&
	                tokenEntity.getExpiresAt().isBefore(LocalDateTime.now())) {
	            		tokenRepository.deleteByjwttoken(token);
	                System.out.println("Token expired (DB timestamp)");
	                return false;
	            }

	            return true;

	        } catch (ExpiredJwtException e) {
	            System.out.println("JWT expired: " + e.getMessage());
	        } catch (SignatureException e) {
	            System.out.println("Invalid JWT signature");
	        } catch (MalformedJwtException e) {
	            System.out.println("Malformed JWT");
	        } catch (UnsupportedJwtException e) {
	            System.out.println("Unsupported JWT");
	        } catch (IllegalArgumentException e) {
	            System.out.println("Illegal argument JWT");
	        }
	        return false;
	    }

	    // Extract all claims token method
	    private Claims extractAllClaims(String token) {
	        Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
	        Jws<Claims> claimsJws = Jwts.parserBuilder()
	                .setSigningKey(key)
	                .build()
	                .parseClaimsJws(token);
	        return claimsJws.getBody();
	    }

		@Override
		 @Transactional
		public LogoutResponse logoutUser(HttpServletRequest request, HttpServletResponse response) {
			// TODO Auto-generated method stub
			User user=(User)request.getAttribute("authenticatedUser");
			if(user==null) {
				return new LogoutResponse("Unauthorized User", null);
			}
			
//			 TokenRepository.find
			String token = extractToken(request);
			
			if(token==null) {
//				Token not found in DB
				return new LogoutResponse("Token not found in DB", null);
			}
			tokenRepository.deleteByjwttoken(token);
//			return null;
			Cookie cookie = new Cookie("jwtToken", null);
			cookie.setHttpOnly(true);          // Protect from JavaScript access
			cookie.setSecure(false);           // Change to true in HTTPS
			cookie.setPath("/");               // Cookie is valid for entire domain
			cookie.setMaxAge(0);    // 1 hours validity
			response.addCookie(cookie);
			
			return new LogoutResponse("Logout successful", null);
		}
		
		public String extractToken(HttpServletRequest request) {
	        // 1️⃣ Try Authorization header first
			//it is not using it also one of method in storeing token a in web client"Bearer"
	        String authHeader = request.getHeader("Authorization");
	        if (authHeader != null && authHeader.startsWith("Bearer ")) {
	            return authHeader.substring(7);
	        }

	        // 2️⃣ If not found, try cookies
	        Cookie[] cookies = request.getCookies();
	        if (cookies != null) {
	            return Arrays.stream(cookies)
	                    .filter(cookie -> "jwtToken".equals(cookie.getName()))
	                    .map(Cookie::getValue)
	                    .findFirst()
	                    .orElse(null);
	        }

	        return null;
	    }

		@Override
		public UserInformationDTO userprofile(HttpServletRequest request) {
		    User user = (User) request.getAttribute("authenticatedUser");
		    if (user == null) {
		        return new UserInformationDTO("Unauthorized User", null);
		    }

		    UserDetails details = userDetailsRepository.findByuser(user);
		    if (details == null) {
		        return new UserInformationDTO("User details not found", null);
		    }

		    UserProfileDTO profile = new UserProfileDTO(
		        details.getName(),
		        details.getAddress(),
		        details.getContactnumber(),
		        user.getUseremail(),
		        user.getRole().getRolename()
		    );

		    return new UserInformationDTO("User Details", profile);
		}

		@Override
		public UserInformationDTO userprofileupdate(UserProfileDTO userProfileDTO, HttpServletRequest request) {
			 User user = (User) request.getAttribute("authenticatedUser");
			    if (user == null) {
			        return new UserInformationDTO("Unauthorized User", null);
			    }

			    UserDetails details = userDetailsRepository.findByuser(user);
			    if (details == null) {
			        return new UserInformationDTO("User details not found", null);
			    }
			    
			    if(userProfileDTO.getAddress()!=null && !userProfileDTO.getAddress().isEmpty()) {
			    		details.setAddress(userProfileDTO.getAddress());
			    }
			    if(userProfileDTO.getName()!=null && !userProfileDTO.getName().isEmpty()) {
		    			details.setName(userProfileDTO.getName());
			    }
			    if(userProfileDTO.getContactNumber()!=null && !userProfileDTO.getContactNumber().isEmpty()) {
			    	details.setContactnumber(userProfileDTO.getContactNumber());
			    }
			    if(userProfileDTO.getEmail()!=null && !userProfileDTO.getEmail().isEmpty()) {
			    	user.setUseremail(userProfileDTO.getEmail());
			    }
			    
			    userRepository.save(user);
			    UserProfileDTO profile = new UserProfileDTO(
				        details.getName(),
				        details.getAddress(),
				        details.getContactnumber(),
				        user.getUseremail(),
				        user.getRole().getRolename()
				    );

				    return new UserInformationDTO("User Details", profile);
		}
		
		@Override
		public UserInformationDTO resetUserPassword(ResetPasswordDTO resetPasswordDTO, HttpServletRequest request) {
		    User user = (User) request.getAttribute("authenticatedUser");
		    if (user == null) {
		        return new UserInformationDTO("Unauthorized User", null);
		    }

		 
		    if (resetPasswordDTO.getOldPassword() == null || resetPasswordDTO.getNewPassword() == null) {
		        return new UserInformationDTO("Old and new passwords are required", null);
		    }

		    
		    if (!passwordEncoder.matches(resetPasswordDTO.getOldPassword(), user.getPassword())) {
		        return new UserInformationDTO("Incorrect old password", null);
		    }

		   
		    if (passwordEncoder.matches(resetPasswordDTO.getNewPassword(), user.getPassword())) {
		        return new UserInformationDTO("New password cannot be same as old password", null);
		    }

		 
		    user.setPassword(passwordEncoder.encode(resetPasswordDTO.getNewPassword()));
		    userRepository.save(user);

		    return new UserInformationDTO("Password updated successfully", null);
		}

}
