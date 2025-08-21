package com.finrapt.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.finrapt.entity.UserAccount;
import com.finrapt.request.UserAccountReq;
import com.finrapt.service.UserAccountService;

@RestController
public class UserAccountController {

	@Autowired
	private UserAccountService userAccountService;
	
	@PostMapping("/saveUser")
	public String saveUser(@RequestBody UserAccountReq userAccount) {
		UserAccount entity = new UserAccount();
		BeanUtils.copyProperties(userAccount, entity);
		
		return userAccountService.saveOrUpdate(entity);
	}
	
	@GetMapping("/getAllUsers")
	public List<UserAccount> getAllUsers(){
		return userAccountService.getAllUsers();
	}
	
	@GetMapping("/getUser/{id}")
	public UserAccount getUserById(@PathVariable Integer id) {
		return userAccountService.getUserAccount(id);
	}
	
	@PatchMapping("/updateUserStatus/{id}/{status}")
	public Boolean updateUserStatus(@PathVariable Integer id, @PathVariable String status) {
		return userAccountService.updateUserAccountStatus(id, status);
	}
	
	@DeleteMapping("/deletUser{id}")
	public Boolean deleteUserAccount(@PathVariable Integer id) {
		return userAccountService.deleteUserAccount(id);
	}
	
}
