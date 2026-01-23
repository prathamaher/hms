package com.hms.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "http://localhost:4172")
@RequiredArgsConstructor
public class AppointmentController {
	
}
