package com.example.pharmacy.repo;

import com.example.pharmacy.model.Verification;
import com.example.pharmacy.model.VerificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationRepo extends JpaRepository<Verification,Long> {
List<Verification> findByStatus(VerificationStatus status);
long countByStatus(VerificationStatus status);
}
