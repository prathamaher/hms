package com.hms.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String email;
    private String password;
    private String role; // ADMIN, DOCTOR, PATIENT
}
