package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.*;

public class InventoryItemRequestDto {

    @NotNull(message = "drugId is required")
    @Positive(message = "drugId must be > 0")
    private Long drugId;

    @Positive(message = "BatchNumber must be > 0")
    private int BatchNumber;

    @NotBlank(message = "ExpiryDate is required")
    @Size(max = 20, message = "ExpiryDate must be <= 20 characters")
    private String ExpiryDate;

    @Min(value = 0, message = "QuantityonHand cannot be negative")
    private long QuantityonHand;

    @NotBlank(message = "ReorderLevel is required")
    @Size(max = 20, message = "ReorderLevel must be <= 20 characters")
    private String ReorderLevel;

    public Long getDrugId() { return drugId; }
    public void setDrugId(Long drugId) { this.drugId = drugId; }

    public int getBatchNumber() { return BatchNumber; }
    public void setBatchNumber(int batchNumber) { BatchNumber = batchNumber; }

    public String getExpiryDate() { return ExpiryDate; }
    public void setExpiryDate(String expiryDate) { ExpiryDate = expiryDate; }

    public long getQuantityonHand() { return QuantityonHand; }
    public void setQuantityonHand(long quantityonHand) { QuantityonHand = quantityonHand; }

    public String getReorderLevel() { return ReorderLevel; }
    public void setReorderLevel(String reorderLevel) { ReorderLevel = reorderLevel; }
}