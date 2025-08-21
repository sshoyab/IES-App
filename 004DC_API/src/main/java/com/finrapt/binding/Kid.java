package com.finrapt.binding;

import java.time.LocalDate;

public class Kid {
	
	private Integer kidSsn;
	
	private String kidName;
	
	private LocalDate kidDob;

	public Integer getKidSsn() {
		return kidSsn;
	}

	public void setKidSsn(Integer kidSsn) {
		this.kidSsn = kidSsn;
	}

	public String getKidName() {
		return kidName;
	}

	public void setKidName(String kidName) {
		this.kidName = kidName;
	}

	public LocalDate getKidDob() {
		return kidDob;
	}

	public void setKidDob(LocalDate kidDob) {
		this.kidDob = kidDob;
	}

}
