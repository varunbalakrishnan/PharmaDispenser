package com.example.pharmacy.config;

import com.example.pharmacy.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * RBAC rules — Roles: PHYSICIAN, PHARMACIST, TECHNICIAN, INVENTORY_MANAGER, ADMIN
 *
 * ┌──────────────────────────┬──────────┬────────────┬───────────┬──────────────────┬───────┐
 * │ Resource                 │ PHYSICIAN│ PHARMACIST │ TECHNICIAN│ INVENTORY_MANAGER│ ADMIN │
 * ├──────────────────────────┼──────────┼────────────┼───────────┼──────────────────┼───────┤
 * │ Drug (read)              │    ✓     │     ✓      │     ✓     │       ✓          │   ✓   │
 * │ Drug (write/delete)      │          │            │           │                  │   ✓   │
 * │ Prescription             │    ✓     │     ✓      │     ✓     │                  │   ✓   │
 * │ Verification / Dispense  │          │     ✓      │     ✓     │                  │   ✓   │
 * │ MAR                      │    ✓     │     ✓      │     ✓     │                  │   ✓   │
 * │ Inventory / Stock        │          │            │     ✓     │       ✓          │   ✓   │
 * │ Vendor / Purchase Orders │          │            │           │       ✓          │   ✓   │
 * │ Reports                  │          │     ✓      │           │       ✓          │   ✓   │
 * │ Notifications            │  all authenticated                                          │
 * │ Audit Logs               │          │            │           │                  │   ✓   │
 * │ User Management          │          │            │           │                  │   ✓   │
 * └──────────────────────────┴──────────┴────────────┴───────────┴──────────────────┴───────┘
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authenticationProvider)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(auth -> auth

                // ── Public ────────────────────────────────────────────────
                .requestMatchers("/PharmaDispense/auth/**").permitAll()
                .requestMatchers("/actuator/health").permitAll()

                // ── User Management: ADMIN only ───────────────────────────
                .requestMatchers("/PharmaDispense/User/**").hasRole("ADMIN")

                // ── Audit Logs: ADMIN only ────────────────────────────────
                .requestMatchers("/PharmaDispense/AuditLogs/**").hasRole("ADMIN")

                // ── Drug: read = all, write = ADMIN only ──────────────────
                .requestMatchers(HttpMethod.GET,    "/PharmaDispense/Drug/**").authenticated()
                .requestMatchers(HttpMethod.POST,   "/PharmaDispense/Drug/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,    "/PharmaDispense/Drug/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/PharmaDispense/Drug/**").hasRole("ADMIN")

                // ── Drug Interactions ─────────────────────────────────────
                .requestMatchers(HttpMethod.GET, "/PharmaDispense/DrugInteraction/**").authenticated()
                .requestMatchers("/PharmaDispense/DrugInteraction/**").hasRole("ADMIN")

                // ── Prescriptions ─────────────────────────────────────────
                .requestMatchers("/PharmaDispense/Prescription/**")
                    .hasAnyRole("PHYSICIAN","PHARMACIST","TECHNICIAN","ADMIN")

                // ── Prescription Items ────────────────────────────────────
                .requestMatchers("/PharmaDispense/PrescriptionItem/**")
                    .hasAnyRole("PHYSICIAN","PHARMACIST","TECHNICIAN","ADMIN")

                // ── Verification ──────────────────────────────────────────
                .requestMatchers("/PharmaDispense/Verification/**")
                    .hasAnyRole("PHARMACIST","TECHNICIAN","ADMIN")

                // ── Dispense Records ──────────────────────────────────────
                .requestMatchers("/PharmaDispense/DispenseRecord/**")
                    .hasAnyRole("PHARMACIST","TECHNICIAN","ADMIN")

                // ── MAR ───────────────────────────────────────────────────
                .requestMatchers("/PharmaDispense/Mar/**")
                    .hasAnyRole("PHYSICIAN","PHARMACIST","TECHNICIAN","ADMIN")

                // ── Inventory ─────────────────────────────────────────────
                .requestMatchers("/PharmaDispense/InventoryItem/**")
                    .hasAnyRole("TECHNICIAN","INVENTORY_MANAGER","ADMIN")

                // ── Stock Transactions ────────────────────────────────────
                .requestMatchers("/PharmaDispense/StockTransaction/**")
                    .hasAnyRole("TECHNICIAN","INVENTORY_MANAGER","ADMIN")

                // ── Vendors (note lowercase v in pharmaDispense) ──────────
                .requestMatchers("/pharmaDispense/vendor/**")
                    .hasAnyRole("INVENTORY_MANAGER","ADMIN")

                // ── Purchase Orders ───────────────────────────────────────
                .requestMatchers("/pharmaDispense/purchase-orders/**")
                    .hasAnyRole("INVENTORY_MANAGER","ADMIN")

                // ── Reports ───────────────────────────────────────────────
                .requestMatchers("/PharmaDispense/PharmacyReport/**")
                    .hasAnyRole("PHARMACIST","INVENTORY_MANAGER","ADMIN")

                // ── Notifications ─────────────────────────────────────────
                .requestMatchers("/PharmaDispense/Notification/**").authenticated()

                // ── POItem ────────────────────────────────────────────────
                .requestMatchers("/PharmaDispense/POItem/**")
                    .hasAnyRole("INVENTORY_MANAGER","ADMIN")

                // ── Anything else needs auth ──────────────────────────────
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
