package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.PurchaseOrderStatus;
import jakarta.validation.constraints.*;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Pattern;

@NoArgsConstructor
public class PurchaseOrderRequestdto {

    @NotNull(message = "Vendor is required")
    private Long vendorID;

    @NotBlank(message = "orderDate is required")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "orderDate must be in format YYYY-MM-DD")
    private String orderDate;

    @JsonProperty("ExpectedDate")
    @NotBlank(message = "ExpectedDate is required")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "ExpectedDate must be in format YYYY-MM-DD")
    private String ExpectedDate;

    @JsonProperty("Status")
    private PurchaseOrderStatus Status;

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

    public PurchaseOrderStatus getStatus() {
        return Status;
    }

    public void setStatus(PurchaseOrderStatus status) {
        Status = status;
    }
}