package com.finrapt.response;

public class DashBoardResponse {
	
	private Long plansCount;
	
	private Long citizensApprovedCount;
	
	private Long citizensDeniedCount;
	
	private Double benefitAmtTotal;

	public Long getPlansCount() {
		return plansCount;
	}

	public void setPlansCount(Long plansCount) {
		this.plansCount = plansCount;
	}

	public Long getCitizensApprovedCount() {
		return citizensApprovedCount;
	}

	public void setCitizensApprovedCount(Long citizensApprovedCount) {
		this.citizensApprovedCount = citizensApprovedCount;
	}

	public Long getCitizensDeniedCount() {
		return citizensDeniedCount;
	}

	public void setCitizensDeniedCount(Long citizensDeniedCount) {
		this.citizensDeniedCount = citizensDeniedCount;
	}

	public Double getBenefitAmtTotal() {
		return benefitAmtTotal;
	}

	public void setBenefitAmtTotal(Double benefitAmtTotal) {
		this.benefitAmtTotal = benefitAmtTotal;
	}
	
}
