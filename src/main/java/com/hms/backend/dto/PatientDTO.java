package com.hms.backend.dto;

import com.hms.backend.entities.BloodGroup;
import com.hms.backend.entities.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {
	private Long id;
	private String firstName;
	private String lastName;
	private Gender gender;
	private BloodGroup bloodGroup;	
	private String familyHistory;	
}
