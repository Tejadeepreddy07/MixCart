package com.example.demo.dto;


public class LogoutResponse {

	 private String message;
	    private Object user;

	    public LogoutResponse(String message, Object user) {
	        this.message = message;
	        this.user = user;
	    }

	    public String getMessage() { return message; }
	    public Object getUser() { return user; }
}
