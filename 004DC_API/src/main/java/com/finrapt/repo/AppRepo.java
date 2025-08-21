package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.AppEntity;

public interface AppRepo extends JpaRepository<AppEntity, Integer> {

	

}
