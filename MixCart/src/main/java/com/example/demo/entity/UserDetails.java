package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "userdetails")
public class UserDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="detail_id")
	int detailid;
	
	@OneToOne
	@JoinColumn(name="user_id",referencedColumnName = "user_id")
	User user;
	
	@Column(name="name",nullable = false, unique = true)
	String name;
	
	@Column(name="address")
	String address;
	
	@Column(name="contact_number",nullable = false, unique = true)
	String contactnumber;

	public UserDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserDetails(int detailid, User user, String name, String address, String contactnumber) {
		super();
		this.detailid = detailid;
		this.user = user;
		this.name = name;
		this.address = address;
		this.contactnumber = contactnumber;
	}

	public UserDetails(User user, String name, String address, String contactnumber) {
		super();
		this.user = user;
		this.name = name;
		this.address = address;
		this.contactnumber = contactnumber;
	}

	public int getDetailid() {
		return detailid;
	}

	public void setDetailid(int detailid) {
		this.detailid = detailid;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(String contactnumber) {
		this.contactnumber = contactnumber;
	}

	
	
}
