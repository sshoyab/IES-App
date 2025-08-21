package com.shoyab.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shoyab.entity.User;

@RestController
public class UserController {

	@GetMapping("/getUser")
	public ResponseEntity<Object> getUserDettails(@RequestBody User user) {

		String ssn = user.getSsn();
		switch (ssn.charAt(0)) {
		case '1':
			user.setState("Rhode Island");
			break;
		case '2':
			user.setState("New Jersey");
			break;
		case '3':
			user.setState("Ohio");
			break;
		case '4':
			user.setState("Texas");
			break;
		case '5':
			user.setState("California");
			break;
		case '6':
			user.setState("Kentucky");
			break;
		default:
			 Map<String, String> response = new HashMap<>();
		        response.put("message", "Invalid Input");
		        return ResponseEntity.ok(response);
		}
		return ResponseEntity.ok(user);
	}

}
