package com.finrapt.service;

import com.finrapt.binding.EligInfo;

public interface EdService {

	public EligInfo determineEligibility(Integer casenum);
	
}
