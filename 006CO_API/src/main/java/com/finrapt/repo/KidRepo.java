package com.finrapt.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.KidEntity;

public interface KidRepo extends JpaRepository<KidEntity, Integer> {

	public List<KidEntity> findByApp_CaseNum(Integer caseNum);
	
}
