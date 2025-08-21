package com.finrapt.response;

public class LoginResponse {

	private Integer userId;
	
	private String name;
	
	private String userRole;
	
	private Boolean isValidLogin;
	
	private String pwdChanged;

	private DashBoardResponse dashBoardResponse;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	public DashBoardResponse getDashBoardResponse() {
		return dashBoardResponse;
	}

	public void setDashBoardResponse(DashBoardResponse dashBoardResponse) {
		this.dashBoardResponse = dashBoardResponse;
	}

	public Boolean getIsValidLogin() {
		return isValidLogin;
	}

	public void setIsValidLogin(Boolean isValidLogin) {
		this.isValidLogin = isValidLogin;
	}

	public String getPwdChanged() {
		return pwdChanged;
	}

	public void setPwdChanged(String pwdChanged) {
		this.pwdChanged = pwdChanged;
	}
	
}
