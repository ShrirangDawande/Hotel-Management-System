package com.example.login.UserDetails.model;

public class AuthenticationRequest {
	
	private String username;
	private String password;
	private long mobileNo;
	private String designation;
	private String email;
	private String gender;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public AuthenticationRequest() {
		super();
		// TODO Auto-generated constructor stub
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

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public AuthenticationRequest(String username, String password, long mobileNo, String designation, String email,
			String gender) {
		super();
		this.username = username;
		this.password = password;
		this.mobileNo = mobileNo;
		this.designation = designation;
		this.email = email;
		this.gender = gender;
	}



	
	

}



