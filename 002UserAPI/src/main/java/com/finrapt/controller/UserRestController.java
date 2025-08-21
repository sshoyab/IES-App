package com.finrapt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.finrapt.request.LoginRequest;
import com.finrapt.request.PwdChangeRequest;
import com.finrapt.request.SignUpRequest;
import com.finrapt.response.LoginResponse;
import com.finrapt.service.UserService;

@RestController
public class UserRestController {

	@Autowired
	private UserService service;

	@PostMapping("/signUp")
	public ResponseEntity<String> userRegistration(@RequestBody SignUpRequest request) {

		String saveUser = service.saveUser(request);

		if (saveUser.contains("Registration Success")) {
			return new ResponseEntity<>(saveUser, HttpStatus.OK);
		} else if (saveUser.contains("Registration Failed")) {
			return new ResponseEntity<>(saveUser, HttpStatus.INTERNAL_SERVER_ERROR);
		} else {
			return new ResponseEntity<>(saveUser, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> userLogin(@RequestBody LoginRequest request) {

		LoginResponse response = service.userLogin(request);
		return new ResponseEntity<>(response, HttpStatus.OK);

	}

	@PostMapping("/update_pwd")
	public ResponseEntity<LoginResponse> updatePwd(@RequestBody PwdChangeRequest request) {

		LoginResponse response = service.updatePwd(request);
		return new ResponseEntity<>(response, HttpStatus.OK);

	}

	@GetMapping("/recover_pwd/{email}")
	public ResponseEntity<String> recoverPwd(@PathVariable String email) {

		Boolean isValid = service.recoverPwd(email);
		if (isValid) {
			return new ResponseEntity<String>("Password sent to your email", HttpStatus.OK);
		} else {
			return new ResponseEntity<String>("Invalid email", HttpStatus.BAD_REQUEST);
		}
	}

}
