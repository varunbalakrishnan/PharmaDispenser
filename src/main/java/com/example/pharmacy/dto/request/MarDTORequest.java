package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MarDTORequest {




    public @NotNull(message = "Drug ID cannot be null") @Positive(message = "Drug ID must be positive") Long getDrugId() {
        return drugId;
    }

    public void setDrugId(@NotNull(message = "Drug ID cannot be null") @Positive(message = "Drug ID must be positive") Long drugId) {
        this.drugId = drugId;
    }

    public @NotNull(message = "Patient cannot be null") String getPatientName() {
        return patientName;
    }

    public void setPatientName(@NotNull(message = "Patient cannot be null") String patientName) {
        this.patientName = patientName;
    }

    public @NotNull(message = "Nurse ID cannot be null") @Positive(message = "Nurse ID must be a positive number") int getNurseId() {
        return nurseId;
    }

    public void setNurseId(@NotNull(message = "Nurse ID cannot be null") @Positive(message = "Nurse ID must be a positive number") int nurseId) {
        this.nurseId = nurseId;
    }

    public @NotBlank(message = "Dose cannot be empty") String getDose() {
        return Dose;
    }

    public void setDose(@NotBlank(message = "Dose cannot be empty") String dose) {
        Dose = dose;
    }

    public @NotNull(message = "Scheduled time cannot be null") LocalDateTime getScheduledTime() {
        return ScheduledTime;
    }

    public void setScheduledTime(@NotNull(message = "Scheduled time cannot be null") LocalDateTime scheduledTime) {
        ScheduledTime = scheduledTime;
    }

    public @NotNull(message = "Administered time cannot be null") LocalDateTime getAdministeredTime() {
        return AdministeredTime;
    }

    public void setAdministeredTime(@NotNull(message = "Administered time cannot be null") LocalDateTime administeredTime) {
        AdministeredTime = administeredTime;
    }

    public @NotNull(message = "Status cannot be null") MARStatus getStatus() {
        return status;
    }

    public void setStatus(@NotNull(message = "Status cannot be null") MARStatus status) {
        this.status = status;
    }

    @NotNull(message = "Drug ID cannot be null")
    @Positive(message = "Drug ID must be positive")
    Long drugId;

    @NotNull(message = "Patient cannot be null")
    String patientName;

    @NotNull(message = "Nurse ID cannot be null")
    @Positive(message = "Nurse ID must be a positive number")
    int nurseId;

    @NotBlank(message = "Dose cannot be empty")
    String Dose;

    @NotNull(message = "Scheduled time cannot be null")
    LocalDateTime ScheduledTime;

    @NotNull(message = "Administered time cannot be null")
    LocalDateTime AdministeredTime;

    @NotNull(message = "Status cannot be null")
    MARStatus status;
}