package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.POItem;
import com.example.pharmacy.model.PurchaseOrderStatus;
import com.example.pharmacy.model.Vendor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
public class PurchaseOrderResponsedto {

    @JsonProperty("POID")
    private Long POID;
    private Long vendorID;
    private String orderDate;
    private String ExpectedDate;
    private PurchaseOrderStatus Status;
    private List<POItem> item;

    public PurchaseOrderStatus getStatus() {
        return Status;
    }

    public void setStatus(PurchaseOrderStatus status) {
        Status = status;
    }

    public Long getPOID() {
        return POID;
    }

    public void setPOID(Long POID) {
        this.POID = POID;
    }

    public Long getVendorID() {
        return vendorID;
    }

    public void setVendorID(Long vendorID) {
        this.vendorID = vendorID;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getExpectedDate() {
        return ExpectedDate;
    }

    public void setExpectedDate(String expectedDate) {
        ExpectedDate = expectedDate;
    }

    public List<POItem> getItem() {
        return item;
    }

    public void setItem(List<POItem> item) {
        this.item = item;
    }


}