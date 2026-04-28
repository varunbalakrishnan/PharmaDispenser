package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.VerificationStatus;
import java.time.LocalDateTime;

public class VerificationResponse {

    private Long verificationId;
    private VerificationStatus status;
    private LocalDateTime verifiedDate;
    private String notes;

    private Long prescriptionId;
    private Integer pharmacistId;

    public VerificationResponse() {}

    public Long getVerificationId() { return verificationId; }
    public void setVerificationId(Long verificationId) { this.verificationId = verificationId; }

    public VerificationStatus getStatus() { return status; }
    public void setStatus(VerificationStatus status) { this.status = status; }

    public LocalDateTime getVerifiedDate() { return verifiedDate; }
    public void setVerifiedDate(LocalDateTime verifiedDate) { this.verifiedDate = verifiedDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Long getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(Long prescriptionId) { this.prescriptionId = prescriptionId; }

    public Integer getPharmacistId() { return pharmacistId; }
    public void setPharmacistId(Integer pharmacistId) { this.pharmacistId = pharmacistId; }
}