package com.finrapt.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "CO_NOTICES")
public class CoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer coid;

	private String noticeStatus;

	private String noticeS3Url;

	private LocalDate noticePrintDate;

	@OneToOne
	@JoinColumn(name = "case_num")
	private AppEntity app;

	public Integer getCoid() {
		return coid;
	}

	public void setCoid(Integer coid) {
		this.coid = coid;
	}

	public String getNoticeStatus() {
		return noticeStatus;
	}

	public void setNoticeStatus(String noticeStatus) {
		this.noticeStatus = noticeStatus;
	}

	public String getNoticeS3Url() {
		return noticeS3Url;
	}

	public void setNoticeS3Url(String noticeS3Url) {
		this.noticeS3Url = noticeS3Url;
	}

	public LocalDate getNoticePrintDate() {
		return noticePrintDate;
	}

	public void setNoticePrintDate(LocalDate noticePritDate) {
		this.noticePrintDate = noticePritDate;
	}

	public AppEntity getApp() {
		return app;
	}

	public void setApp(AppEntity app) {
		this.app = app;
	}

}
