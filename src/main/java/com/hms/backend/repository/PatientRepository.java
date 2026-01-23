package com.hms.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hms.backend.dto.PatientDTO;
import com.hms.backend.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

	@Query("select new com.hms.backend.dto.PatientDTO(p.id,u.firstName,u.lastName,p.gender,p.bloodGroup,p.familyHistory) from Patient p join p.user u")
	List<PatientDTO> getAllPatients();

}
