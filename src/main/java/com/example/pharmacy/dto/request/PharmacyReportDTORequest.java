package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PharmacyReportDTORequest {

    public @Positive(message = "Report ID must be a positive number") Long getReportId() {
        return reportId;
    }

    public void setReportId(@Positive(message = "Report ID must be a positive number") Long reportId) {
        this.reportId = reportId;
    }

    public @NotBlank(message = "Scope cannot be empty") String getScope() {
        return scope;
    }

    public void setScope(@NotBlank(message = "Scope cannot be empty") String scope) {
        this.scope = scope;
    }

    public @NotBlank(message = "Metrics cannot be empty") String getMetrics() {
        return metrics;
    }

    public void setMetrics(@NotBlank(message = "Metrics cannot be empty") String metrics) {
        this.metrics = metrics;
    }

    public @NotNull(message = "Generated date cannot be null") LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(@NotNull(message = "Generated date cannot be null") LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    @Positive(message = "Report ID must be a positive number")
    private Long reportId;

    @NotBlank(message = "Scope cannot be empty")
    private String scope;

    @NotBlank(message = "Metrics cannot be empty")
    private String metrics;

    @NotNull(message = "Generated date cannot be null")
    private LocalDateTime generatedDate;
}