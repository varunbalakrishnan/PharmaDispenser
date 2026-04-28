package com.example.pharmacy.dto.auth;

import com.example.pharmacy.model.Role;

/** Response returned after successful login or registration */
public record AuthResponse(
    String token,
    int userID,
    String name,
    String email,
    Role role
) {}
