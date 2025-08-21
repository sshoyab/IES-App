package com.finrapt.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.finrapt.binding.CitizenApp;
import com.finrapt.service.CitizeAppService;

@RestController
public class CitizenAppRestController {

	@Autowired
	private CitizeAppService service;

	@PostMapping("/app")
	public ResponseEntity<String> createApp(@RequestBody CitizenApp app) {

		String response = service.createCitizenApp(app);

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping("/Applications")
	public ResponseEntity<List<CitizenApp>> getApplications(@PathVariable Integer userId,
			@PathVariable String userType) {

		List<CitizenApp> applications = service.getApplications(userId, userType);

		return new ResponseEntity<>(applications, HttpStatus.OK);
	}
}
