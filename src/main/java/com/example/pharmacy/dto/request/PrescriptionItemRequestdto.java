package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.Prescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class PrescriptionItemRequestdto {

    @Min(value = 1, message = "dose must be >= 1")
    private Integer dose;

    @Min(value = 1, message = "frequency must be >= 1")
    private Integer frequency;

    @Min(value = 1, message = "durationDays must be >= 1")
    private Integer durationDays;

    @Min(value = 1, message = "quantity must be >= 1")
    private Integer quantity;

    @NotNull(message = "drugObj is required")
    @JsonProperty("DrugObj")
    private Drug DrugObj;

    @NotNull(message = "prescription is required")
    private Prescription prescription;

    @AssertTrue(message = "prescription.prescriptionId is required and must be positive")
    public boolean isPrescriptionIdValid() {
        return prescription != null && prescription.getPrescriptionId() != null && prescription.getPrescriptionId() > 0;
    }

    @AssertTrue(message = "drugObj.drugId is required and must be positive")
    public boolean isDrugIdValid() {
        return DrugObj != null && DrugObj.getDrugId() != null && DrugObj.getDrugId() > 0;
    }

    public Drug getDrugObj() { return DrugObj; }
    public void setDrugObj(Drug drugObj) { DrugObj = drugObj; }
    public Prescription getPrescription() { return prescription; }
    public void setPrescription(Prescription prescription) { this.prescription = prescription; }
    public Integer getDose() { return dose; }
    public void setDose(Integer dose) { this.dose = dose; }
    public Integer getFrequency() { return frequency; }
    public void setFrequency(Integer frequency) { this.frequency = frequency; }
    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}