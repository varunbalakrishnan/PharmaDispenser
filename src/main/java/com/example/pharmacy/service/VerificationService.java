package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.VerificationRequest;
import com.example.pharmacy.dto.response.VerificationResponse;
import com.example.pharmacy.exception.AccessDeniedException;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.model.Role;
import com.example.pharmacy.model.User;
import com.example.pharmacy.model.Verification;
import com.example.pharmacy.model.VerificationStatus;
import com.example.pharmacy.repo.PrescriptionRepo;
import com.example.pharmacy.repo.UserRepo;
import com.example.pharmacy.repo.VerificationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VerificationService {

    @Autowired
    private VerificationRepo verificationRepo;

    @Autowired
    private PrescriptionRepo prescriptionRepo;

    @Autowired
    private UserRepo userRepo;

    public VerificationResponse verifyPrescription(
            Long prescriptionId,
            Integer pharmacistId,
            VerificationStatus status,
            VerificationRequest request
    ) {
        // Defensive checks (do not change flow; just fail fast with clear messages)
        if (prescriptionId == null || prescriptionId <= 0) {
            throw new BadRequestException("Invalid prescriptionId");
        }
        if (pharmacistId == null || pharmacistId <= 0) {
            throw new BadRequestException("Invalid pharmacistId");
        }
        if (status == null) {
            throw new BadRequestException("Verification status is required");
        }

        User pharmacist = userRepo.findById(pharmacistId)
                .orElseThrow(() -> new ResourceNotFoundException("Pharmacist not found"));

        // Role check (same logic)
        if (pharmacist.getRole() != Role.PHARMACIST) {
            throw new AccessDeniedException("Only pharmacist can verify prescriptions");
        }

        Prescription prescription = prescriptionRepo.findById(prescriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));

        // Create and populate Verification (same logic)
        Verification verification = new Verification();
        verification.setPrescription(prescription);
        verification.setPharmacist(pharmacist);
        verification.setStatus(status);
        verification.setNotes(request != null ? request.getNotes() : null);

        if (status == VerificationStatus.VERIFIED) {
            verification.setVerifiedDate(LocalDateTime.now());
            prescription.setStatus("VERIFIED"); // logic preserved as-is (string status)
            prescriptionRepo.save(prescription);
        } else {
            verification.setVerifiedDate(null);
        }

        Verification saved = verificationRepo.save(verification);
        return toResponse(saved);
    }

    public List<VerificationResponse> getVerifiedPrescriptions() {
        return verificationRepo.findByStatus(VerificationStatus.VERIFIED)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public long getVerifiedCount() {
        return verificationRepo.countByStatus(VerificationStatus.VERIFIED);
    }

    private VerificationResponse toResponse(Verification v) {
        VerificationResponse res = new VerificationResponse();
        res.setVerificationId(v.getVerificationId());
        res.setStatus(v.getStatus());
        res.setVerifiedDate(v.getVerifiedDate());
        res.setNotes(v.getNotes());

        if (v.getPrescription() != null) {
            res.setPrescriptionId(v.getPrescription().getPrescriptionId());
        }
        if (v.getPharmacist() != null) {
            res.setPharmacistId(v.getPharmacist().getUserID());
        }
        return res;
    }
}