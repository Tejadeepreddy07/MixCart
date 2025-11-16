package com.example.demo.dto;

public class ProductRespone {

	 private String message;
	    private Object data;

	    public ProductRespone(String message, Object data) {
	        this.message = message;
	        this.data = data;
	    }

	    public String getMessage() { return message; }
	    public Object getData() { return data; }
}
