package com.finrapt.restcontroller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.finrapt.binding.Education;
import com.finrapt.binding.Income;
import com.finrapt.binding.Kids;
import com.finrapt.binding.PlanSelection;
import com.finrapt.binding.Summary;
import com.finrapt.service.DcService;

@RestController
public class DcRestController {

	@Autowired
	private DcService service;

	@GetMapping("/plan-names")
	public ResponseEntity<Map<Integer, String>> getPlanNames() {
		Map<Integer, String> planeNames = service.getPlaneNames();
		return new ResponseEntity<>(planeNames, HttpStatus.OK);
	}

	@PostMapping("/plan-selection")
	public ResponseEntity<String> updatePlanSelection(@RequestBody PlanSelection planSelection){
		Boolean status = service.updatePlanSelection(planSelection);
		if(status) {
			return new ResponseEntity<>("Plan selection success",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Plan selection failed",HttpStatus.INTERNAL_SERVER_ERROR);	
		}
	}
	
	@PostMapping("/income")
	public ResponseEntity<String> saveIncome(@RequestBody Income income){
		Boolean status = service.saveIncome(income);
		if(status) {
			return new ResponseEntity<>("Income data saved",HttpStatus.CREATED);
		}else {
			return new ResponseEntity<>("Income save failed",HttpStatus.INTERNAL_SERVER_ERROR);	
		}
	}
	
	@PostMapping("/education")
	public ResponseEntity<String> saveEducation(@RequestBody Education education){
		Boolean status = service.saveEducation(education);
		if(status) {
			return new ResponseEntity<>("Education data saved",HttpStatus.CREATED);
		}else {
			return new ResponseEntity<>("Education save failed",HttpStatus.INTERNAL_SERVER_ERROR);	
		}
	}
	
	@PostMapping("/save-kids")
	public ResponseEntity<String> saveKids(@RequestBody Kids kids){
		Boolean status = service.saveKids(kids);
		if(status) {
			return new ResponseEntity<>("Kids data saved",HttpStatus.CREATED);
		}else {
			return new ResponseEntity<>("Kids save failed",HttpStatus.INTERNAL_SERVER_ERROR);	
		}
	}
	
	@GetMapping("/summary/{caseNum}")
	public ResponseEntity<Summary> getSummary(@PathVariable Integer caseNum){
		Summary summaryInfo = service.getSummaryInfo(caseNum);
		return new ResponseEntity<>(summaryInfo,HttpStatus.OK);
	}
}
