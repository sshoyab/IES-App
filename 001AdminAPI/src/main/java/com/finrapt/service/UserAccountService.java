package com.finrapt.service;

import java.util.List;

import com.finrapt.entity.UserAccount;

public interface UserAccountService {

	public String saveOrUpdate(UserAccount userAccount) ;
	
	public List<UserAccount> getAllUsers();
	
	public UserAccount getUserAccount(Integer userId);
	
	public boolean deleteUserAccount (Integer userId);
	
	public boolean updateUserAccountStatus(Integer userId, String status);
	
}
