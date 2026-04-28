package com.example.pharmacy.service;

import com.example.pharmacy.dto.auth.AuthResponse;
import com.example.pharmacy.dto.auth.LoginRequest;
import com.example.pharmacy.dto.auth.RegisterRequest;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.UserRepo;
import com.example.pharmacy.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Handles registration and login.
 * Returns a JWT on success.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Register a new user.
     * Endpoint is restricted to ADMIN only (enforced in SecurityConfig).
     */
    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.email())) {
            throw new IllegalArgumentException("Email already registered: " + req.email());
        }
        User user = new User();
        user.setName(req.name());
        user.setEmail(req.email());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setPhone(req.phone());
        user.setRole(req.role());
        user.setEnabled(true);
        userRepo.save(user);

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getUserID(), user.getName(), user.getEmail(), user.getRole());
    }

    /**
     * Authenticate with email + password, return JWT.
     */
    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email(), req.password())
        );
        User user = userRepo.findByEmail(req.email())
                .orElseThrow(() -> new RuntimeException("User not found"));
        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getUserID(), user.getName(), user.getEmail(), user.getRole());
    }
}
