package com.example.pharmacy.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Request body for POST /PharmaDispense/auth/login */
public record LoginRequest(
    @Email @NotBlank String email,
    @NotBlank String password
) {}
