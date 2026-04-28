package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.Size;

public class VerificationRequest {
    @Size(max = 500, message = "notes cannot exceed 500 characters")
    private String notes;

    public VerificationRequest() {}

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}