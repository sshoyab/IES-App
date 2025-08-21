package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.CoEntity;

public interface CoRepo extends JpaRepository<CoEntity, Integer> {

}
