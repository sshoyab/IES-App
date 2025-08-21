package com.finrapt.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finrapt.binding.EligInfo;
import com.finrapt.entity.AppEntity;
import com.finrapt.entity.CoEntity;
import com.finrapt.entity.EducationEntity;
import com.finrapt.entity.IncomeEntity;
import com.finrapt.entity.KidEntity;
import com.finrapt.entity.PlanEntity;
import com.finrapt.repo.AppRepo;
import com.finrapt.repo.CoRepo;
import com.finrapt.repo.EducationRepo;
import com.finrapt.repo.IncomeRepo;
import com.finrapt.repo.KidRepo;
import com.finrapt.repo.PlanRepo;

@Service
public class EdServiceImpl implements EdService {

	@Autowired
	private AppRepo appRepo;

	@Autowired
	private PlanRepo planRepo;

	@Autowired
	private IncomeRepo incomeRepo;

	@Autowired
	private KidRepo kidRepo;

	@Autowired
	private EducationRepo educationRepo;

	@Autowired
	private CoRepo coRepo;

	@Override
	public EligInfo determineEligibility(Integer casenum) {

		EligInfo eligInfo = new EligInfo();

		AppEntity appEntity = appRepo.findById(casenum).get();
		Integer planId = appEntity.getPlanId();

		PlanEntity planEntity = planRepo.findById(planId).get();
		String planName = planEntity.getPlanName();

		eligInfo.setPlanName(planName);
		eligInfo.setCaseNum(casenum);

		IncomeEntity incomeEntity = incomeRepo.findByApp_CaseNum(casenum);

		if (planName.equals("SNAP")) {

			if (incomeEntity.getSalaryIncome() <= 3000) {
				eligInfo.setPlanStatus("Approved");
			} else {
				eligInfo.setPlanStatus("Denied");
				eligInfo.setDenialRsn("High income");
			}

		} else if (planName.equals("CCAP")) {

			Double salaryIncome = incomeEntity.getSalaryIncome();
			List<KidEntity> kids = kidRepo.findByApp_CaseNum(casenum);

			boolean isValid = true;

			for (KidEntity kid : kids) {
				LocalDate kidDob = kid.getKidDob();
				int years = Period.between(kidDob, LocalDate.now()).getYears();

				if (years > 16) {
					isValid = false;
					break;
				}
			}

			if (isValid && salaryIncome <= 300 && !(kids.isEmpty())) {
				eligInfo.setPlanStatus("Approved");
			} else {
				eligInfo.setPlanStatus("Denied");
			}

			if (!isValid) {
				eligInfo.setPlanStatus("Kid age above 16");
			}

			if (salaryIncome > 300) {
				eligInfo.setPlanStatus("High income");
			}

			if (kids.isEmpty()) {
				eligInfo.setPlanStatus("No kids available");
			}

		} else if (planName.equals("Medicaid")) {

			Double salaryIncome = incomeEntity.getSalaryIncome();
			Double propertyIncome = incomeEntity.getPropertyIncome();
			Double rentIncome = incomeEntity.getRentIncome();

			if (salaryIncome <= 300 && ((propertyIncome + rentIncome) <= 0)) {
				eligInfo.setPlanStatus("Approved");
			} else {
				eligInfo.setPlanStatus("Denied");
				eligInfo.setDenialRsn("High income");
			}

		} else if (planName.equals("Medicare")) {

			LocalDate dob = appEntity.getDob();
			int years = Period.between(dob, LocalDate.now()).getYears();

			if (years >= 65) {

				eligInfo.setPlanStatus("Approved");
			} else {
				eligInfo.setPlanStatus("Denied");
				eligInfo.setDenialRsn("Age not matched");
			}

		} else if (planName.equals("RIW")) {
			EducationEntity educationEntity = educationRepo.findByApp_CaseNum(casenum);
			Integer gradYear = educationEntity.getGradYear();

			if (gradYear != null && incomeEntity == null) {
				eligInfo.setPlanStatus("Approved");
			} else {
				eligInfo.setPlanStatus("Denied");
			}

			if (gradYear == null) {
				eligInfo.setDenialRsn("Under graduate");
			}

			if (incomeEntity != null) {
				eligInfo.setDenialRsn("Allready employee");
			}
		}

		if (eligInfo.getPlanStatus().equals("Approved")) {
			eligInfo.setPlanStartDate(LocalDate.now());
			eligInfo.setPlanEndDate(LocalDate.now().plusMonths(6));
			eligInfo.setBenefitAmt(2000.00);
		}

		generateCorrespondence(appEntity);

		return eligInfo;
	}

	private void generateCorrespondence( AppEntity appEntity) {
		
		CoEntity coEntity = new CoEntity();
		coEntity.setNoticeStatus("Pending");
		coEntity.setApp(appEntity);
		coRepo.save(coEntity);
		
	}

}
