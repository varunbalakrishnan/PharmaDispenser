package com.example.pharmacy.config;

import com.example.pharmacy.model.Role;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Seeds the default ADMIN account on first startup.
 * Credentials are read from application.properties.
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedAdmin(
            @Value("${app.init.admin.email:admin@pharma.local}") String adminEmail,
            @Value("${app.init.admin.password:Admin@1234}") String adminPassword,
            @Value("${app.init.admin.name:System Admin}") String adminName
    ) {
        return args -> {
            if (userRepo.existsByEmail(adminEmail)) {
                log.info("Admin user already exists — skipping seed.");
                return;
            }
            User admin = new User();
            admin.setName(adminName);
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            userRepo.save(admin);
            log.info("✅  Default admin created: {}", adminEmail);
            log.warn("⚠️  Change the default admin password in production!");
        };
    }
}
