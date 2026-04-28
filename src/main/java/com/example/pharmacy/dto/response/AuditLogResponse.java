package com.example.pharmacy.dto.response;

import java.time.LocalDateTime;

public class AuditLogResponse {

    private Integer auditID;
    private Integer userId;
    private String action;
    private String resource;
    private LocalDateTime timestamp;
    private String metadata;

    // ---- Getters & Setters ----
    public Integer getAuditID() { return auditID; }
    public void setAuditID(Integer auditID) { this.auditID = auditID; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getResource() { return resource; }
    public void setResource(String resource) { this.resource = resource; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
}