package com.finrapt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finrapt.entity.CitizenAppEntity;
import java.util.List;

@Repository
public interface CitizenAppRepo extends JpaRepository<CitizenAppEntity, Integer> {

	public CitizenAppEntity findByCitizenSsn(Long citizenSsn);

	public List<CitizenAppEntity> findByCreatedBy(Integer userId);

}
