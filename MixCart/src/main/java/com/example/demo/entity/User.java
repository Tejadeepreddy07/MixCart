package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="user_id")
	int userid;
	
	@Column(name="user_email",nullable = false, unique = true)
	String useremail;
	@Column(name="password",nullable = false)
	String password;
	@Column(name="is_active")
	boolean isactive=true;
	
	@OneToOne
	@JoinColumn(name="role_id",referencedColumnName = "role_id")
	Role role;
	
	@Column(name="created_at",updatable = false)
	LocalDateTime createdAt=LocalDateTime.now();
	@Column(name="updated_at",nullable = false)
	LocalDateTime updatedAt=LocalDateTime.now();
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(int userid, String useremail, String password, boolean isactive, Role role, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.userid = userid;
		this.useremail = useremail;
		this.password = password;
		this.isactive = isactive;
		this.role = role;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	public User(String useremail, String password, boolean isactive, Role role, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.useremail = useremail;
		this.password = password;
		this.isactive = isactive;
		this.role = role;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public boolean isIsactive() {
		return isactive;
	}
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
}
