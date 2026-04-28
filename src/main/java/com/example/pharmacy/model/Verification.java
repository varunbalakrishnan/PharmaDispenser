package com.example.pharmacy.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Verification")
public class Verification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long verificationId;

    @Enumerated(EnumType.STRING)
    private VerificationStatus status;

    private LocalDateTime verifiedDate;

    private String notes;

    @OneToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pharmacist_id")
    private User pharmacist;

    // --- Getters/Setters ---

    public Long getVerificationId() {
        return verificationId;
    }
    public void setVerificationId(Long verificationId) {
        this.verificationId = verificationId;
    }

    public VerificationStatus getStatus() {
        return status;
    }
    public void setStatus(VerificationStatus status) {
        this.status = status;
    }

    public LocalDateTime getVerifiedDate() {
        return verifiedDate;
    }
    public void setVerifiedDate(LocalDateTime verifiedDate) {
        this.verifiedDate = verifiedDate; // <-- don't force now() here
    }

    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Prescription getPrescription() {
        return prescription;
    }
    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
    }

    public User getPharmacist() {
        return pharmacist;
    }
    public void setPharmacist(User pharmacist) {
        this.pharmacist = pharmacist;
    }
}