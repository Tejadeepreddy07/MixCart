package com.example.demo.security;

import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.entity.User;
import com.example.demo.service.LoginAuthService;

@WebFilter(urlPatterns = {"/api/*","/admin/*"})
@Component
public class AuthenticationFilter implements Filter {

    private final LoginAuthService authService;

    @Autowired
    public AuthenticationFilter(LoginAuthService authService) {
        this.authService = authService;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI();

        // ✅ Allow login/register endpoints
        if (path.equals("/api/users/register") || path.equals("/api/auth/login") ) {
            chain.doFilter(request, response);
            return;
        }

        // ✅ Handle preflight CORS requests
        if (httpRequest.getMethod().equalsIgnoreCase("OPTIONS")) {
            handleCorsResponse(httpResponse);
            return;
        }

        // ✅ Extract token from Authorization header or cookies
        String token = extractToken(httpRequest);
        System.out.println(" Received token: " + token);

        if (token == null || !authService.validateToken(token)) {
            unauthorized(httpResponse, "Invalid or missing token");
            return;
        }

        // ✅ Get user from token (DB lookup)
        Optional<User> userOptional = authService.extractUsername(token);
        if (userOptional.isEmpty()) {
            unauthorized(httpResponse, "Unauthorized user: not found");
            return;
        }
        
     // ADMIN ONLY routes
        if (path.startsWith("/admin/")) {

            User user = userOptional.get(); // already validated

            System.out.println(user.getRole().getRolename().equalsIgnoreCase("Admin"));
//            user.getRole()
            if (!user.getRole().getRolename().equalsIgnoreCase("Admin")) {
                forbidden(httpResponse, "Access denied: Admins only");
                return;
            }
        }


        // ✅ Attach user to request
        httpRequest.setAttribute("authenticatedUser", userOptional.get());

        chain.doFilter(request, response);
    }

    public String extractToken(HttpServletRequest request) {
        // 1️⃣ Try Authorization header first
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

    private void forbidden(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"" + message + "\"}");
    }

    
    private void handleCorsResponse(HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setStatus(HttpServletResponse.SC_OK);
    }

    private void unauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"" + message + "\"}");
    }
}
