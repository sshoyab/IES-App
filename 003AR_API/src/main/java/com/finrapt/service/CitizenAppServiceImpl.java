package com.finrapt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.finrapt.binding.CitizenApp;
import com.finrapt.entity.CitizenAppEntity;
import com.finrapt.repo.CitizenAppRepo;

@Service
public class CitizenAppServiceImpl implements CitizeAppService {

	private String SSA_API_URL = "http://192.168.3.1:8080/ssn{ssn}";

	@Autowired
	private CitizenAppRepo repo;

	@Override
	public String createCitizenApp(CitizenApp citizenApp) {

		Long citizenSsn = citizenApp.getCitizenSsn();

		CitizenAppEntity appEntity = repo.findByCitizenSsn(citizenSsn);

		if (appEntity != null) {
			return "Duplicate Application";
		}

		RestTemplate rt = new RestTemplate();
		ResponseEntity<String> forEntity = rt.getForEntity(SSA_API_URL, String.class, citizenSsn);

		String body = forEntity.getBody();

		if (body.equals("Rhode Island")) {
			CitizenAppEntity entity = new CitizenAppEntity();
			BeanUtils.copyProperties(citizenApp, entity);

			CitizenAppEntity save = repo.save(entity);

			return "Application created with case number - " + save.getCaseNum();
		}

		return "Invalid SSN";
	}

	@Override
	public List<CitizenApp> getApplications(Integer userId, String userType) {

		List<CitizenAppEntity> entities = null;
		List<CitizenApp> apps = new ArrayList<>();

		if ("Admin".equals(userType)) {
			entities = repo.findAll();
		} else {
			entities = repo.findByCreatedBy(userId);
		}

		for (CitizenAppEntity entity : entities) {
			CitizenApp app = new CitizenApp();
			BeanUtils.copyProperties(entity, app);
			apps.add(app);
		}

		return apps;
	}

}
