package com.hms.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.backend.entities.Appointment;
import com.hms.backend.entities.User;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {


}
