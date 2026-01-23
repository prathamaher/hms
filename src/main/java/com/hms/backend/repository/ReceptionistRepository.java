package com.hms.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.backend.entities.User;

public interface ReceptionistRepository extends JpaRepository<User, Integer> {


}
