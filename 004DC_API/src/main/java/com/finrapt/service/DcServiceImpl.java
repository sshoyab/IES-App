package com.finrapt.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finrapt.binding.Education;
import com.finrapt.binding.Income;
import com.finrapt.binding.Kid;
import com.finrapt.binding.Kids;
import com.finrapt.binding.PlanSelection;
import com.finrapt.binding.Summary;
import com.finrapt.entity.AppEntity;
import com.finrapt.entity.EducationEntity;
import com.finrapt.entity.IncomeEntity;
import com.finrapt.entity.KidEntity;
import com.finrapt.entity.PlanEntity;
import com.finrapt.entity.UserEntity;
import com.finrapt.repo.AppRepo;
import com.finrapt.repo.EducationRepo;
import com.finrapt.repo.IncomeRepo;
import com.finrapt.repo.KidRepo;
import com.finrapt.repo.PlanRepo;
import com.finrapt.repo.UserEntityRepo;

@Service
public class DcServiceImpl implements DcService {

	@Autowired
	private PlanRepo planRepo;

	@Autowired
	private AppRepo appRepo;

	@Autowired
	private IncomeRepo incomeRepo;

	@Autowired
	private UserEntityRepo userRepo;

	@Autowired
	private EducationRepo educationRepo;

	@Autowired
	private KidRepo kidRepo;

	@Override
	public Map<Integer, String> getPlaneNames() {

		List<PlanEntity> plans = planRepo.findAll();

		Map<Integer, String> plansMap = new HashMap<>();

		for (PlanEntity entity : plans) {
			plansMap.put(entity.getPlanId(), entity.getPlanName());
		}

		return plansMap;
	}

	@Override
	public Boolean updatePlanSelection(PlanSelection planSelection) {

		Integer caseNum = planSelection.getCaseNum();

		Optional<AppEntity> findById = appRepo.findById(caseNum);
		UserEntity userEntity = userRepo.findById(planSelection.getUserId()).get();

		if (findById.isPresent()) {
			AppEntity appEntity = findById.get();
			appEntity.setPlanId(planSelection.getPlanId());

			appEntity.setUser(userEntity);

			appRepo.save(appEntity);
			return true;
		}
		return false;
	}

	@Override
	public Boolean saveIncome(Income income) {

		IncomeEntity entity = new IncomeEntity();
		BeanUtils.copyProperties(income, entity);

		Integer caseNum = income.getCaseNum();
		Integer userId = income.getUserId();

		AppEntity appEntity = appRepo.findById(caseNum).get();
		UserEntity userEntity = userRepo.findById(userId).get();

		entity.setApp(appEntity);
		entity.setUser(userEntity);

		incomeRepo.save(entity);

		return true;
	}

	@Override
	public Boolean saveEducation(Education education) {

		Integer caseNum = education.getCaseNum();
		Integer userId = education.getUserId();

		AppEntity appEntity = appRepo.findById(caseNum).get();
		UserEntity userEntity = userRepo.findById(userId).get();

		EducationEntity entity = new EducationEntity();
		BeanUtils.copyProperties(education, entity);

		entity.setUser(userEntity);
		entity.setApp(appEntity);

		educationRepo.save(entity);

		return true;
	}

	@Override
	public Boolean saveKids(Kids kids) {

		Integer caseNum = kids.getCaseNum();
		Integer userId = kids.getUserId();

		AppEntity appEntity = appRepo.findById(caseNum).get();
		UserEntity userEntity = userRepo.findById(userId).get();

		List<Kid> kidsList = kids.getKidsList();

		for (Kid kid : kidsList) {

			KidEntity entity = new KidEntity();
			BeanUtils.copyProperties(kid, entity);

			entity.setApp(appEntity);
			entity.setUser(userEntity);

			kidRepo.save(entity);

		}

		return true;
	}

	@Override
	public Summary getSummaryInfo(Integer caseNum) {

		Summary summary = new Summary();

		AppEntity appEntity = appRepo.findById(caseNum).get();

		PlanEntity planEntity = planRepo.findById(appEntity.getPlanId()).get();

		IncomeEntity incomeEntity = incomeRepo.findByApp_CaseNum(caseNum);

		EducationEntity educationEntity = educationRepo.findByApp_CaseNum(caseNum);

		List<KidEntity> kidEntities = kidRepo.findByApp_CaseNum(caseNum);

		summary.setCaseNum(caseNum);
		summary.setPlanName(planEntity.getPlanName());

		Income income = new Income();
		BeanUtils.copyProperties(incomeEntity, income);
		summary.setIncome(income);

		Education education = new Education();
		BeanUtils.copyProperties(educationEntity, education);
		summary.setEducation(education);

		List<Kid> kidList = new ArrayList<>();

		for (KidEntity entity : kidEntities) {
			Kid kid = new Kid();
			BeanUtils.copyProperties(entity, kid);
			kidList.add(kid);
		}

		Kids Kids = new Kids();
		Kids.setKidsList(kidList);

		summary.setKids(Kids);

		return summary;
	}

}
