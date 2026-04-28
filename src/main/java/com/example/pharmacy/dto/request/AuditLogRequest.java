package com.example.pharmacy.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class AuditLogRequest {

    // Either use this:
    private NestedUser user;

    // Or this:
    @Positive(message = "userId must be positive")
    private Integer userId;

    @NotBlank(message = "action is required")
    @Size(max = 50, message = "action cannot exceed 50 characters")
    private String action;

    @NotBlank(message = "resource is required")
    @Size(max = 200, message = "resource cannot exceed 200 characters")
    private String resource;

    // Optional; if null, service may set LocalDateTime.now()
    private LocalDateTime timestamp;

    @Size(max = 2000, message = "metadata cannot exceed 2000 characters")
    private String metadata;

    // ---- Getters & Setters ----
    public NestedUser getUser() { return user; }
    public void setUser(NestedUser user) { this.user = user; }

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

    // Minimal nested user holder to match your entity structure if used
    public static class NestedUser {
        @NotNull(message = "user.userID is required when 'user' is provided")
        @Positive(message = "user.userID must be positive")
        private Integer userID;
        public Integer getUserID() { return userID; }
        public void setUserID(Integer userID) { this.userID = userID; }
    }
}