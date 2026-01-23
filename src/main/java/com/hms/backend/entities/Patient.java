package com.hms.backend.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "patients")
@AttributeOverride(name = "id", column = @Column(name = "patient_id"))
//Lombok annotations
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true, exclude = "user")
public class Patient extends BaseEntity {
	@Enumerated(EnumType.STRING)
	@Column(name = "blood_group")
	private BloodGroup bloodGroup;
	@Column(name = "family_history", length = 500)
	private String familyHistory;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	// Patient 1----->1 User
	@OneToOne(cascade = CascadeType.ALL)
	// mandatory , otherwise MappingException is thrown !
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	// add required arguments constructor
	public Patient(BloodGroup bloodGroup, String familyHistory, Gender gender) {
		super();
		this.bloodGroup = bloodGroup;
		this.familyHistory = familyHistory;
		this.gender = gender;
	}
}
