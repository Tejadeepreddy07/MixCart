package com.example.demo.security;

import com.example.demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;

public final class AdminSecurity {
    private AdminSecurity() {}

    public static boolean isAdmin(HttpServletRequest request) {
        Object obj = request.getAttribute("authenticatedUser");
        if (obj instanceof User user) {
        	System.out.println(user.getRole().getRolename().equalsIgnoreCase("Admin"));
        	System.out.println(user.getRole() != null);
            return user.getRole() != null && 
                   (user.getRole().getRolename().equalsIgnoreCase("Admin") ||
                    user.getRole().getRoleid() == 1);
        }
        return false;
    }
}
