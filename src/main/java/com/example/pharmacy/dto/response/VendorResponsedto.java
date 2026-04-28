package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.model.VendorStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
public class VendorResponsedto {

    private long VendorID;

    private String Name;
    private long ContactInfo;
    private long Rating;
    private VendorStatus Status;

    public long getVendorID() {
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

    private List<PurchaseOrder> purchaseOrders;
}
