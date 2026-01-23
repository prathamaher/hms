package com.hms.backend.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.hms.backend.dto.ApiResponse;
import com.hms.backend.dto.PatientDTO;
import com.hms.backend.dto.PatientRegDTO;
import com.hms.backend.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class patientServiceImpl implements PatientService {

	private final PatientRepository patientRepository;
	private final ModelMapper mapper;

	@Override
	public ApiResponse registerNewPatient(PatientRegDTO reqDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PatientDTO getPatientDetailsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PatientDTO> getAllPatients() {

		return patientRepository.getAllPatients();
	}

}
