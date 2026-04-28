package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.*;
import java.util.Date;

public class StockTransactionRequestDto {

    @NotBlank(message = "TransactionType is required")
    @Size(max = 20, message = "TransactionType must be <= 20 characters")
    // If you want to restrict to specific codes later (e.g., A/R), we can add a @Pattern without changing the type.
    private String TransactionType;

    @Min(value = 1, message = "Quantity must be >= 1")
    private long Quantity;

    @NotNull(message = "TransactionDate is required")
    @PastOrPresent(message = "TransactionDate cannot be in the future")
    private Date TransactionDate;

    @Min(value = 1, message = "ReferenceID must be >= 1")
    private long ReferenceID;

    public String getTransactionType() { return TransactionType; }
    public void setTransactionType(String transactionType) { TransactionType = transactionType; }

    public long getQuantity() { return Quantity; }
    public void setQuantity(long quantity) { Quantity = quantity; }

    public Date getTransactionDate() { return TransactionDate; }
    public void setTransactionDate(Date transactionDate) { TransactionDate = transactionDate; }

    public long getReferenceID() { return ReferenceID; }
    public void setReferenceID(long referenceID) { ReferenceID = referenceID; }
}