package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.EducationEntity;

public interface EducationRepo extends JpaRepository<EducationEntity, Integer> {

	public EducationEntity findByApp_CaseNum(Integer caseNum);

}
