package com.finrapt.request;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class UserAccountReq {

	private String fullName;

	private String email;

	private Long phNo;

	private String gender;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dob;

	private Long ssn;

	public UserAccountReq() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserAccountReq(String fullName, String email, Long phNo, String gender, LocalDate dob, Long ssn) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.phNo = phNo;
		this.gender = gender;
		this.dob = dob;
		this.ssn = ssn;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getPhNo() {
		return phNo;
	}

	public void setPhNo(Long phNo) {
		this.phNo = phNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public Long getSsn() {
		return ssn;
	}

	public void setSsn(Long ssn) {
		this.ssn = ssn;
	}

}
