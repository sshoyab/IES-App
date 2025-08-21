package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finrapt.entity.UserEntity;

public interface UserEntityRepo extends JpaRepository<UserEntity, Integer> {

}
