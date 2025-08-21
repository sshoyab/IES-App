package com.finrapt.service;

import java.util.Map;

import com.finrapt.binding.Education;
import com.finrapt.binding.Income;
import com.finrapt.binding.Kids;
import com.finrapt.binding.PlanSelection;
import com.finrapt.binding.Summary;

public interface DcService {
	
	public Map<Integer, String> getPlaneNames();
	
	public Boolean updatePlanSelection(PlanSelection planSelection);
	
	public Boolean saveIncome(Income income);
	
	public Boolean saveEducation(Education education);
	
	public Boolean saveKids(Kids kids);
	
	public Summary getSummaryInfo(Integer caseNum);

}
