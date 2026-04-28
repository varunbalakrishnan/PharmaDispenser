package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.PurchaseOrder;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class POItemRequestdto {

    @NotNull(message = "purchaseOrder is required")
    private PurchaseOrder purchaseOrder;

    @JsonProperty("OrderedQty")
    @Min(value = 0, message = "OrderedQty must be >= 0")
    private long OrderedQty;

    @JsonProperty("ReceivedQty")
    @Min(value = 0, message = "ReceivedQty must be >= 0")
    private long ReceivedQty;

    @NotNull(message = "drugObj is required")
    @JsonProperty("DrugObj")
    private Drug DrugObj;

    @AssertTrue(message = "purchaseOrder.POID is required and must be positive")
    public boolean isPOIDValid() {
        return purchaseOrder != null && purchaseOrder.getPOID() != null && purchaseOrder.getPOID() > 0;
    }

    @AssertTrue(message = "drugObj.drugId is required and must be positive")
    public boolean isDrugIdValid() {
        return DrugObj != null && DrugObj.getDrugId() != null && DrugObj.getDrugId() > 0;
    }

    public PurchaseOrder getPurchaseOrder() { return purchaseOrder; }
    public void setPurchaseOrder(PurchaseOrder purchaseOrder) { this.purchaseOrder = purchaseOrder; }
    public Drug getDrugObj() { return DrugObj; }
    public void setDrugObj(Drug drugObj) { DrugObj = drugObj; }
    public long getOrderedQty() { return OrderedQty; }
    public void setOrderedQty(long orderedQty) { OrderedQty = orderedQty; }
    public long getReceivedQty() { return ReceivedQty; }
    public void setReceivedQty(long receivedQty) { ReceivedQty = receivedQty; }
}