package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.UserInfoEntity;

public interface UserInfoRepository extends JpaRepository<UserInfoEntity, Integer> {

	public UserInfoEntity findByEmail(String email);

}
