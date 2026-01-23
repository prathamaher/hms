package com.hms.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.backend.services.PatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class AdminController {

	// private final AppointmentService appointmentService;
	// private final DoctorService doctorService;
	private final PatientService patientService;

	@GetMapping("/patients")
	public ResponseEntity<?> getAllPatients() {

		return ResponseEntity.status(HttpStatus.OK).body(patientService.getAllPatients());
	}
}
