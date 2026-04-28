package com.example.pharmacy.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class PrescriptionRequest {

    @Positive(message = "prescriptionId must be positive")
    Long prescriptionId;

    @NotNull(message = "patientId is required")
    @Positive(message = "patientId must be positive")
    Long patientId;

    // Optional: allow null because service sets createdDate when creating, if needed
    LocalDateTime createdDate;

    @NotBlank(message = "status is required")
    String status;

    @Positive(message = "user_id must be positive")
    int user_id;

    // Optional list; if present, must contain positive ids
    List<@NotNull @Positive(message = "item id must be positive") Long> itemIds;

    // --- Your existing getters/setters retained for compatibility ---
    public int getUser_id() { return user_id; }
    public void setUser_id(int user_id) { this.user_id = user_id; }
    public Long getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(Long prescriptionId) { this.prescriptionId = prescriptionId; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Long> getItemIds() { return itemIds; }
    public void setItemIds(List<Long> itemIds) { this.itemIds = itemIds; }
}