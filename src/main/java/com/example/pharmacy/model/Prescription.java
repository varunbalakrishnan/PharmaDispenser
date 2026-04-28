package com.example.pharmacy.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
//@Entity
//@Table(name = "Prescription")
//@Getter @Setter @NoArgsConstructor @AllArgsConstructor
//@Data
//public class Prescription {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long prescriptionId;
//
//    private Long patientId;
//   // private Long physicianId;
//    private LocalDateTime createdDate;
//    private String status;
//
//    public User getPhysician() {
//        return physician;
//    }
//
//    public void setPhysician(User physician) {
//        this.physician = physician;
//    }
//
//    @ManyToOne
//    @JoinColumn(name="physician_id")
//   // @JsonIgnoreProperties({"prescription"})
//    private User physician;

//    public void setCreatedDate(LocalDateTime now) {
//    }
//
//    public void setStatus(String created) {
//    }

//    public Verification getVerification() {
//        return verification;
//    }
//
//    public void setVerification(Verification verification) {
//        this.verification = verification;
//    }

    //    public List<PrescriptionItem> getListofprescription() {
//        return listofprescription;
//    }
//
//    public void setListofprescription(List<PrescriptionItem> listofprescription) {
//        this.listofprescription = listofprescription;
//    }
//    public Verification getVerificationtable() {
//        return verificationtable;
//    }
//    public void setVerificationtable(Verification verificationtable) {
//        this.verificationtable = verificationtable;
//    }

//        @ManyToOne
//        Verification verificationtable;
//        @JsonManagedReference
//        @OneToMany(mappedBy = "prescription")
//
//        @JsonIgnoreProperties({
//                "prescription",
//                "hibernateLazyInitializer",
//                "handler"
//        })
//        private List<Verification> verificationList=new ArrayList<>();
//    @ManyToOne
//    DispenseRecord record;
//    @OneToOne(mappedBy = "prescription")
//     private Verification verification;
//


@Entity
@Table(name = "Prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prescriptionId;

    private Long patientId;

    private LocalDateTime createdDate;

    private String status;

    @ManyToOne
    @JoinColumn(name = "physician_id")
    private User physician;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<PrescriptionItem> item=new ArrayList<>();
    // --- Getters/Setters ---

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

    public List<PrescriptionItem> getItem() {
        return item;
    }

    public void setItem(List<PrescriptionItem> item) {
        this.item = item;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getPhysician() {
        return physician;
    }

    public void setPhysician(User physician) {
        this.physician = physician;
    }
}
