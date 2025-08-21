package com.finrapt.binding;

import java.time.LocalDate;

public class CitizenApp {
	private Integer caseNum;

	private String citizenName;

	private String citizenEmail;

	private Long citizenPhNo;

	private String citizenGender;

	private LocalDate Dob;

	private Long citizenSsn;

	private LocalDate creatwdDate;

	private LocalDate updatedDate;

	private Integer createdBy;

	public Integer getCaseNum() {
		return caseNum;
	}

	public void setCaseNum(Integer caseNum) {
		this.caseNum = caseNum;
	}

	public String getCitizenName() {
		return citizenName;
	}

	public void setCitizenName(String citizenName) {
		this.citizenName = citizenName;
	}

	public String getCitizenEmail() {
		return citizenEmail;
	}

	public void setCitizenEmail(String citizenEmail) {
		this.citizenEmail = citizenEmail;
	}

	public Long getCitizenPhNo() {
		return citizenPhNo;
	}

	public void setCitizenPhNo(Long citizenPhNo) {
		this.citizenPhNo = citizenPhNo;
	}

	public String getCitizenGender() {
		return citizenGender;
	}

	public void setCitizenGender(String citizenGender) {
		this.citizenGender = citizenGender;
	}

	public LocalDate getDob() {
		return Dob;
	}

	public void setDob(LocalDate dob) {
		Dob = dob;
	}

	public Long getCitizenSsn() {
		return citizenSsn;
	}

	public void setCitizenSsn(Long citizenSsn) {
		this.citizenSsn = citizenSsn;
	}

	public LocalDate getCreatwdDate() {
		return creatwdDate;
	}

	public void setCreatwdDate(LocalDate creatwdDate) {
		this.creatwdDate = creatwdDate;
	}

	public LocalDate getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDate updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
	
}
