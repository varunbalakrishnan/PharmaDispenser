package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MarDTOResponse {
    int MARID;
    Long drugId;
    String patientName;
    int nurseId;
    String Dose;

    public int getMARID() {
        return MARID;
    }

    public void setMARID(int MARID) {
        this.MARID = MARID;
    }

    public Long getDrugId() {
        return drugId;
    }

    public void setDrugId(Long drugId) {
        this.drugId = drugId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getNurseId() {
        return nurseId;
    }

    public void setNurseId(int nurseId) {
        this.nurseId = nurseId;
    }

    public String getDose() {
        return Dose;
    }

    public void setDose(String dose) {
        Dose = dose;
    }

    public LocalDateTime getScheduledTime() {
        return ScheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        ScheduledTime = scheduledTime;
    }

    public LocalDateTime getAdministeredTime() {
        return AdministeredTime;
    }

    public void setAdministeredTime(LocalDateTime administeredTime) {
        AdministeredTime = administeredTime;
    }

    public MARStatus getStatus() {
        return status;
    }

    public void setStatus(MARStatus status) {
        this.status = status;
    }

    LocalDateTime ScheduledTime;
    LocalDateTime AdministeredTime;
    MARStatus status;
}
