package com.hms.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.backend.dto.ApiResponse;
import com.hms.backend.dto.PatientDTO;
import com.hms.backend.dto.PatientRegDTO;
import com.hms.backend.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


public interface PatientService {
	
	ApiResponse registerNewPatient(PatientRegDTO reqDTO);
	
	PatientDTO getPatientDetailsByUserId(Long userId);
	
	List<PatientDTO> getAllPatients();

}
