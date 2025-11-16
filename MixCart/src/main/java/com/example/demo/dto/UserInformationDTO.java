package com.example.demo.dto;

public class UserInformationDTO {

	  	private String message;
	  	private Object obj;
		public UserInformationDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
		public UserInformationDTO(String message, Object obj) {
			super();
			this.message = message;
			this.obj = obj;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public Object getObj() {
			return obj;
		}
		public void setObj(Object obj) {
			this.obj = obj;
		}
	  	
	  	
//		String name;
//	    String address;
//	    String contactNumber;
//	    String email;
	    
	    
}
