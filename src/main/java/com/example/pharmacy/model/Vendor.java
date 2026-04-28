package com.example.pharmacy.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "VendorID"
)
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long VendorID;

    private String Name;
    private long ContactInfo;
    private long Rating;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, length = 50)
    private VendorStatus Status;


    @OneToMany(mappedBy = "vendor")
    private List<PurchaseOrder> purchaseOrders;

    public Long getVendorID() {
        return VendorID;
    }

    public void setVendorID(long vendorID) {
        VendorID = vendorID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public long getContactInfo() {
        return ContactInfo;
    }

    public void setContactInfo(long contactInfo) {
        ContactInfo = contactInfo;
    }

    public long getRating() {
        return Rating;
    }

    public void setRating(long rating) {
        Rating = rating;
    }

    public VendorStatus getStatus() {
        return Status;
    }

    public void setStatus(VendorStatus status) {
        Status = status;
    }

    public List<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(List<PurchaseOrder> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }
}
