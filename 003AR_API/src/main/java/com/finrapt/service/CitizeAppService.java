package com.finrapt.service;

import java.util.List;

import com.finrapt.binding.CitizenApp;

public interface CitizeAppService {

	public String createCitizenApp(CitizenApp citizenApp);
	
	public List<CitizenApp> getApplications(Integer userId, String userType);
	
}
