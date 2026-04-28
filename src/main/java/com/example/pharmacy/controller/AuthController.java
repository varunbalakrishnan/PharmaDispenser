package com.example.pharmacy.controller;

import com.example.pharmacy.dto.auth.AuthResponse;
import com.example.pharmacy.dto.auth.LoginRequest;
import com.example.pharmacy.dto.auth.RegisterRequest;
import com.example.pharmacy.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication endpoints.
 *
 * POST /PharmaDispense/auth/login    — public, returns JWT
 * POST /PharmaDispense/auth/register — ADMIN only, creates a new user
 */
@RestController
@RequestMapping("/PharmaDispense/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }
}
