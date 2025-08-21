package com.finrapt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finrapt.entity.UserAccount;
import com.finrapt.repo.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {
	
	@Autowired
	private UserAccountRepo userAccountRepo;

	@Override
	public String saveOrUpdate(UserAccount userAccount) {
		// TODO Auto-generated method stub
		
		userAccountRepo.save(userAccount);
		
		if(userAccount.getUserId() == null) {
			return "User Record Save";
		}else {
			return "User Record Updated";
		}
			
	}

	@Override
	public List<UserAccount> getAllUsers() {
		// TODO Auto-generated method stub
		return userAccountRepo.findAll();
	}

	@Override
	public UserAccount getUserAccount(Integer userId) {
		// TODO Auto-generated method stub
		
		Optional<UserAccount> findByById = userAccountRepo.findById(userId);
		if(findByById.isPresent()) {
			return findByById.get();
		}
		return null;
	}

	@Override
	public boolean deleteUserAccount(Integer userId) {
		// TODO Auto-generated method stub
		boolean existsById = userAccountRepo.existsById(userId);
		if(existsById) {
			return true;
		}
		return false;
	}

	@Override
	public boolean updateUserAccountStatus(Integer userId, String status) {
		// TODO Auto-generated method stub
		try {
		userAccountRepo.updateUserAccountStatus(userId, status);
		return true;
		}catch (Exception e) {
			// TODO: handle exception
		}
		return false;
	}

}
