package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())  // disable CSRF for Postman testing
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers(
            				   "/api/users/register",
            				   "/api/auth/login",
            				   "/api/auth/logout",
            				   "/api/auth/user/profile",
            				   "/api/auth/user/update",
            				   "/api/auth/user/reset",
            				   "/api/products/**",
            				   "/api/cart/**",
            				   "/api/payment/**",
            				   "/api/order/**",
            				   "/admin/**"
            				).permitAll()
            		.anyRequest().authenticated()                   // secure others
            )
            .formLogin(form -> form.disable())  // disable login form
            .httpBasic(httpBasic -> {});        // basic auth enabled if needed

        return http.build();
    }
}
