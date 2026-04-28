package com.example.pharmacy.dto.response;

import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.PurchaseOrder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class POItemResponsedto {

    private long POItemID;
    private long POID;
    private long OrderedQty;
    private long ReceivedQty;
    private long DrugID;

    public long getPOItemID() {
        return POItemID;
    }

    public void setPOItemID(long POItemID) {
        this.POItemID = POItemID;
    }

    public long getPOID() {
        return POID;
    }

    public void setPOID(long POID) {
        this.POID = POID;
    }

    public long getOrderedQty() {
        return OrderedQty;
    }

    public void setOrderedQty(long orderedQty) {
        OrderedQty = orderedQty;
    }

    public long getReceivedQty() {
        return ReceivedQty;
    }

    public void setReceivedQty(long receivedQty) {
        ReceivedQty = receivedQty;
    }

    public long getDrugID() {
        return DrugID;
    }

    public void setDrugID(long drugID) {
        DrugID = drugID;
    }
}
