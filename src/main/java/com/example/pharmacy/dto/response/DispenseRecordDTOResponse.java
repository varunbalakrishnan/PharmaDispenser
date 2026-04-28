package com.example.pharmacy.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DispenseRecordDTOResponse {
    Long prescriptionId;
    Long dispensedQuantity;
    LocalDate dispensedDate;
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
