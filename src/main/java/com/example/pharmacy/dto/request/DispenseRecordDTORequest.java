package com.example.pharmacy.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

import java.time.LocalDate;

@Data
public class DispenseRecordDTORequest {
    @NotNull(message = "Prescription ID cannot be null")
    @Positive(message = "Prescription ID must be a positive number")
    Long prescriptionId;

    @NotNull(message = "Dispensed Quantity cannot be null")
    @Positive(message = "Dispensed Quantity must be greater than 0")
    Long dispensedQuantity;

    @NotNull(message = "Dispensed Date cannot be null")
    @PastOrPresent(message = "Dispensed Date cannot be in the future")
    LocalDate dispensedDate;

    @Positive(message = "User ID must be a positive number")
    int userId;

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Long getDispensedQuantity() {
        return dispensedQuantity;
    }

    public void setDispensedQuantity(Long dispensedQuantity) {
        this.dispensedQuantity = dispensedQuantity;
    }

    public LocalDate getDispensedDate() {
        return dispensedDate;
    }

    public void setDispensedDate(LocalDate dispensedDate) {
        this.dispensedDate = dispensedDate;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

}
