package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.PrescriptionItem;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PrescriptionResponse {

    Long prescriptionId;

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<PrescriptionItem> getItemIds() {
        return itemIds;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setItemIds(List<PrescriptionItem> itemIds) {
        this.itemIds = itemIds;
    }

    Long patientId;
    LocalDateTime createdDate;
    String status;
    int user_id;
    List<PrescriptionItem> itemIds;
}