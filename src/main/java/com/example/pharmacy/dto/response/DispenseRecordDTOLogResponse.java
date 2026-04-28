package com.example.pharmacy.dto.response;

import lombok.*;

import java.time.LocalDate;

public class DispenseRecordDTOLogResponse {
    public Long getDrugId() {
        return drugId;
    }

    public void setDrugId(Long drugId) {
        this.drugId = drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public DispenseRecordDTOLogResponse(Long drugId, String drugName, int quantity, LocalDate date) {
        this.drugId = drugId;
        this.drugName = drugName;
        this.quantity = quantity;
        this.date = date;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    private Long drugId;
    private String drugName;
    private int quantity;
    private LocalDate date;
}
