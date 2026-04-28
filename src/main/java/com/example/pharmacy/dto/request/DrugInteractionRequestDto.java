package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.*;

public class DrugInteractionRequestDto {

    @NotNull(message = "drug_id is required")
    @Positive(message = "drug_id must be a positive number")
    private Long drug_id;

    @NotNull(message = "interactingdrug_id is required")
    @Positive(message = "interactingdrug_id must be a positive number")
    private Long interactingdrug_id;

    @NotBlank(message = "Severity is required")
    @Size(max = 30, message = "Severity must be <= 30 characters")
    private String Severity;

    @Size(max = 255, message = "Description must be <= 255 characters")
    private String Description;

    public Long getDrug_id() { return drug_id; }
    public void setDrug_id(Long drug_id) { this.drug_id = drug_id; }

    public Long getInteractingdrug_id() { return interactingdrug_id; }
    public void setInteractingdrug_id(Long interactingdrug_id) { this.interactingdrug_id = interactingdrug_id; }

    public String getSeverity() { return Severity; }
    public void setSeverity(String severity) { Severity = severity; }

    public String getDescription() { return Description; }
    public void setDescription(String description) { Description = description; }
}