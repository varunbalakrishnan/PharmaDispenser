package com.example.pharmacy.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "DispenseRecord")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class DispenseRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int dispenseId;

    public int getDispenseId() {
        return dispenseId;
    }

    public void setDispenseId(int dispenseId) {
        this.dispenseId = dispenseId;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @OneToOne
    @JoinColumn(name="Prescription ID")
    Prescription prescription;


    private Long dispensedQuantity;
    private LocalDate dispensedDate;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="Pharmacist ID")
    private User user;

}