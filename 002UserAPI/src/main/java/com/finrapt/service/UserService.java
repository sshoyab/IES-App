package com.finrapt.service;

import com.finrapt.request.LoginRequest;
import com.finrapt.request.PwdChangeRequest;
import com.finrapt.request.SignUpRequest;
import com.finrapt.response.LoginResponse;

public interface UserService {

	public String saveUser(SignUpRequest request);
	
	public LoginResponse userLogin(LoginRequest request);
	
	public LoginResponse updatePwd(PwdChangeRequest request);
	
	public Boolean recoverPwd(String email);
	
}
