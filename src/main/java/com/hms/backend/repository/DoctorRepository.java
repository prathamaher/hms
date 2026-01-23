package com.hms.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.backend.entities.Doctor;
import com.hms.backend.entities.User;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {


}
