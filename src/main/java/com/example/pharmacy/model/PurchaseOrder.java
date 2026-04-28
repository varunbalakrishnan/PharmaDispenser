package com.example.pharmacy.model;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "purchase_order")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "POID")
    private Long POID;

    private String orderDate;
    private String ExpectedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, length = 50)
    private PurchaseOrderStatus Status;

    public void setStatus(PurchaseOrderStatus status) {
        Status = status;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "VendorID", nullable = true)
    private Vendor vendor;

    @OneToMany(
            mappedBy = "purchaseOrder",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<POItem> item = new ArrayList<>(); // CHANGED: fixed generics brackets

    public void addItem(POItem poItem) {
        item.add(poItem);
        poItem.setPurchaseOrder(this);
    }

    public void removeItem(POItem poItem) {
        item.remove(poItem);
        poItem.setPurchaseOrder(null);
    }

    public Long getPOID() {
        return POID;
    }

    public void setPOID(Long POID) {
        this.POID = POID;
    }

    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }

    public String getExpectedDate() { return ExpectedDate; }
    public void setExpectedDate(String expectedDate) { ExpectedDate = expectedDate; }


    public Vendor getVendor() { return vendor; }
    public void setVendor(Vendor vendor) { this.vendor = vendor; }

    public List<POItem> getItem() { return item; }
    public void setItem(List<POItem> item) { this.item = item; }

    public PurchaseOrderStatus getStatus() {
        return Status;
    }
}