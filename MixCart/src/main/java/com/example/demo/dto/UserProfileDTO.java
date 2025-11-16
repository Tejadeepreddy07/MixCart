package com.example.demo.dto;
public class UserProfileDTO {
    private String name;
    private String address;
    private String contactNumber;
    private String email;
    private String roleName;

    // Constructor
    public UserProfileDTO(String name, String address, String contactNumber, String email, String roleName) {
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
        this.email = email;
        this.roleName = roleName;
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public String getRoleName() { return roleName; }

	public void setName(String name) {
		this.name = name;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
    
}
