package com.example.pharmacy.model;

import com.example.pharmacy.model.PurchaseOrder;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "POItem")
public class POItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "POItemID")
    private long POItemID;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "POID")
    @JsonBackReference
    private PurchaseOrder purchaseOrder;


    private long OrderedQty;
    private long ReceivedQty;


    @ManyToOne(fetch = FetchType.LAZY)
    @JsonAlias("DrugObj")
    @JoinColumn(name = "drug_id")
    private Drug DrugObj;


    public long getPOItemID() {
        return POItemID;
    }

    public void setPOItemID(long POItemID) {
        this.POItemID = POItemID;
    }

    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public long getReceivedQty() {
        return ReceivedQty;
    }

    public void setReceivedQty(long receivedQty) {
        ReceivedQty = receivedQty;
    }

    public long getOrderedQty() {
        return OrderedQty;
    }

    public void setOrderedQty(long orderedQty) {
        OrderedQty = orderedQty;
    }

    public Drug getDrugObj() {
        return DrugObj;
    }

    public void setDrugObj(Drug drugObj) {
        DrugObj = drugObj;
    }
}
