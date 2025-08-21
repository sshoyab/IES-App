package com.shoyab.entity;

public class User {

	private String name;
	private String ssn;
	private String dob;
	private String gender;
	private String state;

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String name, String ssn, String dob, String gender, String state) {
		super();
		this.name = name;
		this.ssn = ssn;
		this.dob = dob;
		this.gender = gender;
		this.state = state;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

}