
package com.finrapt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.finrapt.entity.UserInfoEntity;
import com.finrapt.repo.UserInfoRepository;
import com.finrapt.request.LoginRequest;
import com.finrapt.request.PwdChangeRequest;
import com.finrapt.request.SignUpRequest;
import com.finrapt.response.DashBoardResponse;
import com.finrapt.response.LoginResponse;
import com.finrapt.utils.EmailUtils;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserInfoRepository userRepository;

	@Autowired
	private EmailUtils emailUtils;

	@Override
	public String saveUser(SignUpRequest request) {

		UserInfoEntity user = userRepository.findByEmail(request.getEmail());

		if (user != null) {
			return "Email Already Exist...";
		}

		String tempPwd = genrateTempPwd();

		request.setPwd(tempPwd);
		request.setPwdChanged("false");

		UserInfoEntity entity = new UserInfoEntity();
		BeanUtils.copyProperties(request, entity);
		userRepository.save(entity);

		String subject = "IES - Account Created";

		String body = "Your password to login : " + tempPwd;

		Boolean emailIsSent = emailUtils.sendEmail(request.getEmail(), subject, body);

		if (emailIsSent) {
			return "Registration Success";
		} else {
			return "Registration Failed";
		}
	}

	@Override
	public LoginResponse userLogin(LoginRequest request) {

		LoginResponse response = new LoginResponse();

		UserInfoEntity entity = new UserInfoEntity();
		entity.setEmail(request.getEmail());
		entity.setPwd(request.getPwd());

		Example<UserInfoEntity> of = Example.of(entity);

		List<UserInfoEntity> entities = userRepository.findAll(of);

		if (!entities.isEmpty()) {
			UserInfoEntity user = entities.get(0);

			response.setUserId(user.getUserId());
			response.setUserRole(user.getUserRole());

			if (user.isPwdChanged().equals("true")) {

				response.setPwdChanged("true");
				response.setIsValidLogin(true);

				DashBoardResponse dashboard = new DashBoardResponse();
				dashboard.setPlansCount(25l);
				dashboard.setBenefitAmtTotal(5500.00);
				dashboard.setCitizensApprovedCount(850l);
				dashboard.setCitizensDeniedCount(53l);

				response.setDashBoardResponse(dashboard);

			} else {

				response.setPwdChanged("false");
				response.setIsValidLogin(true);

			}
		} else {

			response.setIsValidLogin(false);

		}

		return response;
	}

	@Override
	public LoginResponse updatePwd(PwdChangeRequest request) {

		LoginResponse response = new LoginResponse();

		Integer userId = request.getUserId();

		Optional<UserInfoEntity> findById = userRepository.findById(userId);

		if (findById.isPresent()) {
			UserInfoEntity entity = findById.get();
			entity.setPwd(request.getPwd());
			entity.setPwdChanged("true");
			userRepository.save(entity);

			response.setUserId(entity.getUserId());
			response.setName(entity.getName());
			response.setUserRole(entity.getUserRole());
			response.setIsValidLogin(true);
			response.setPwdChanged("true");

			DashBoardResponse dashboard = new DashBoardResponse();
			dashboard.setPlansCount(25l);
			dashboard.setBenefitAmtTotal(5500.00);
			dashboard.setCitizensApprovedCount(850l);
			dashboard.setCitizensDeniedCount(53l);

			response.setDashBoardResponse(dashboard);

		}

		return response;
	}

	@Override
	public Boolean recoverPwd(String email) {

		UserInfoEntity user = userRepository.findByEmail(email);

		if (user == null) {
			return false;
		}

		String subject = "IES - Recover Password ";

		String body = "Your Password : " + user.getPwd();

		return emailUtils.sendEmail(email, subject, body);
	}

	public String genrateTempPwd() {

		String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvxyz";

		int n = 5;

		StringBuilder sb = new StringBuilder(n);

		for (int i = 0; i < n; i++) {

			int index = (int) (AlphaNumericString.length() * Math.random());

			sb.append(AlphaNumericString.charAt(index));
		}

		return sb.toString();
	}

}
