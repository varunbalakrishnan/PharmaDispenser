package com.example.pharmacy.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Medication_Administration_Records")
public class MAR {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int MARID;                 // Primary Key

    @ManyToOne
    @JoinColumn(name = "DrugID")
    private Drug Drug;     // Foreign Key → Drug table

    private String PatientName;      // Foreign Key -> Patient table

    @ManyToOne
    @JoinColumn(name = "nurseID")
    private User nurse; // Nurse is current User

    @Column(length = 50)
    private String Dose;

    @Column(name="scheduled_time",nullable = true)
    private LocalDateTime ScheduledTime;

    public int getMARID() {
        return MARID;
    }

    public void setMARID(int MARID) {
        this.MARID = MARID;
    }

    public Drug getDrug() {
        return Drug;
    }

    public void setDrug(Drug drug) {
        Drug = drug;
    }

    public String getPatientName() {
        return PatientName;
    }

    public void setPatientName(String patientName) {
        PatientName = patientName;
    }

    public User getNurse() {
        return nurse;
    }

    public void setNurse(User nurse) {
        this.nurse = nurse;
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

    @Column(name="administered_time",nullable = true)
    private LocalDateTime AdministeredTime; // nullable

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private MARStatus status;        // SCHEDULED/COMPLETED/MISSED


}


