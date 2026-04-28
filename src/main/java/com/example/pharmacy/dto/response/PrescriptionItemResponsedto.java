package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.Prescription;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class PrescriptionItemResponsedto {

    private Long PrescriptionItemID;
    private Integer dose;
    private Integer frequency;
    private Integer durationDays;
    private Integer quantity;

    public Long getPrescriptionItemID() {
        return PrescriptionItemID;
    }

    public void setPrescriptionItemID(Long prescriptionItemID) {
        PrescriptionItemID = prescriptionItemID;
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

    public Long getDrugId() {
        return DrugId;
    }

    public void setDrugId(Long drugId) {
        DrugId = drugId;
    }

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    private Long DrugId;
    private Long prescriptionId;
}
