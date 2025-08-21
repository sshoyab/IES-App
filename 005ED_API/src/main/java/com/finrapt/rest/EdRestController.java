package com.finrapt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.finrapt.binding.EligInfo;
import com.finrapt.service.EdService;

@RestController
public class EdRestController {

	@Autowired
	private EdService edservice;

	@GetMapping("/elig/{caseNum}")
	public ResponseEntity<EligInfo> fetchEliginfo(@PathVariable Integer caseNum) {
		EligInfo eligInfo = edservice.determineEligibility(caseNum);

		return new ResponseEntity<>(eligInfo, HttpStatus.OK);
	}

}
