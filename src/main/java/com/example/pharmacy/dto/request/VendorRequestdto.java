package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.VendorStatus;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class VendorRequestdto {
    public @NotBlank(message = "Name is required") @Size(max = 100, message = "Name must be at most 100 characters") String getName() {
        return Name;
    }

    public void setName(@NotBlank(message = "Name is required") @Size(max = 100, message = "Name must be at most 100 characters") String name) {
        Name = name;
    }

    public @Positive(message = "ContactInfo must be a positive number") long getContactInfo() {
        return ContactInfo;
    }

    public void setContactInfo(@Positive(message = "ContactInfo must be a positive number") long contactInfo) {
        ContactInfo = contactInfo;
    }

    public @Min(value = 0, message = "Rating must be >= 0") @Max(value = 5, message = "Rating must be <= 5") long getRating() {
        return Rating;
    }

    public void setRating(@Min(value = 0, message = "Rating must be >= 0") @Max(value = 5, message = "Rating must be <= 5") long rating) {
        Rating = rating;
    }

    public VendorStatus getStatus() {
        return Status;
    }

    public void setStatus(@NotNull(message = "Status is required") VendorStatus status) {
        Status = status;
    }

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String Name;

    // If ContactInfo is a phone number, you can use a pattern. Otherwise, keep as is.
    @Positive(message = "ContactInfo must be a positive number")
    private long ContactInfo;

    @Min(value = 0, message = "Rating must be >= 0")
    @Max(value = 5, message = "Rating must be <= 5")
    private long Rating;

    @NotNull(message = "Status is required")
    private VendorStatus Status;
}