package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.IncomeEntity;

public interface IncomeRepo extends JpaRepository<IncomeEntity, Integer> {

	public IncomeEntity findByApp_CaseNum(Integer caseNum);
	
}
