package com.hms.backend.dto;

import org.hibernate.validator.constraints.Length;

import com.hms.backend.entities.BloodGroup;
import com.hms.backend.entities.Gender;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegDTO {
	@Valid
	private UserRegDTO userDetails;
	@NotNull
	private Gender gender;
	@NotNull
	private BloodGroup bloodGroup;
	@NotBlank
	@Length(max = 500)
	private String familyHistory;
}
