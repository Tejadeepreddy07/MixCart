package com.example.demo.dto;

public class LoginResponse {

	 private String message;
	    private Object user;

	    public LoginResponse(String message, Object user) {
	        this.message = message;
	        this.user = user;
	    }

	    public String getMessage() { return message; }
	    public Object getUser() { return user; }
}
