package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.VerificationRequest;
import com.example.pharmacy.dto.response.VerificationResponse;
import com.example.pharmacy.model.VerificationStatus;
import com.example.pharmacy.service.VerificationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/PharmaDispense/Verification")
@Validated
public class VerificationController {

    @Autowired
    private VerificationService verificationService;

    @PostMapping("/{prescriptionId}/{pharmacistId}/{status}")
    public VerificationResponse verifyPrescription(
            @PathVariable @Min(value = 1, message = "prescriptionId must be positive") Long prescriptionId,
            @PathVariable @Min(value = 1, message = "pharmacistId must be positive") Integer pharmacistId,
            @PathVariable VerificationStatus status,
            @Valid @RequestBody(required = false) VerificationRequest request
    ) {
        return verificationService.verifyPrescription(prescriptionId, pharmacistId, status, request);
    }

    @GetMapping("/viewList")
    public List<VerificationResponse> getVerifiedPrescriptions() {
        return verificationService.getVerifiedPrescriptions();
    }

    @GetMapping("verified/count")
    public long getVerifiedCount() {
        return verificationService.getVerifiedCount();
    }
}
