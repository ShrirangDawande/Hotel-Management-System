package com.example.login.UserDetails.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="usersdata")
public class UserModel {
	
	@Id
	private String id;
	private String username;
	private String email;
	private long mobileNo;
	private String gender;
	private String designation;
    private String password;
	
	public UserModel() {

	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
   public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
//	public UserModel(String id, String username, String password) {
//		super();
//		this.id = id;
//		this.username = username;
//		this.password = password;
//	}
	
	

	public UserModel(String id, String username, String email, long mobileNo, String gender, String designation,
			String password) {
		super();
		this.id = id;
		this.username = username;
		this.email = email;
		this.mobileNo = mobileNo;
		this.gender = gender;
		this.designation = designation;
		this.password = password;
	}
}
