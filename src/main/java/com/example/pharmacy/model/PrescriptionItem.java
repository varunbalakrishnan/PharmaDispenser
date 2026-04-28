package com.example.pharmacy.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "prescription_item")
public class PrescriptionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PrescriptionItemID") // <-- the ONLY AUTO_INCREMENT PK
    private Long PrescriptionItemID;


    public Long getPrescriptionItemID() {
        return PrescriptionItemID;
    }

    public void setPrescriptionItemID(Long prescriptionItemID) {
        PrescriptionItemID = prescriptionItemID;
    }

    public Drug getDrugObj() {
        return DrugObj;
    }

    public void setDrugObj(Drug drugObj) {
        DrugObj = drugObj;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
    }

    public Integer getDose() {
        return dose;
    }

    public void setDose(Integer dose) {
        this.dose = dose;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public void setFrequency(Integer frequency) {
        this.frequency = frequency;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "drugId", nullable = false)
    private Drug DrugObj;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "prescriptionId", nullable = false)
    @JsonBackReference
    private Prescription prescription;

    @Column(name = "dose")
    private Integer dose;
    @Column(name = "frequency")
    private Integer frequency;
    @Column(name = "duration_days")
    private Integer durationDays;
    @Column(name = "quantity")
    private Integer quantity;
}
