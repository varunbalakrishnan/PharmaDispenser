package com.example.pharmacy.dto.request;

import com.example.pharmacy.model.NotificationCategory;
import com.example.pharmacy.model.NotificationStatus;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class NotificationDTORequest {
    @NotBlank(message = "Message cannot be empty")
    String message;

    @NotNull(message = "Category cannot be null")
    NotificationCategory category;

    @NotNull(message = "Status cannot be null")
    NotificationStatus status;

    @NotNull(message = "Creation date cannot be null")
    LocalDateTime creationDate;

    @NotNull(message = "User IDs cannot be null")
    @Size(min = 1, message = "At least one user ID is required")
    List<@Positive(message = "Each user ID must be positive")Integer> userIds;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationCategory getCategory() {
        return category;
    }

    public void setCategory(NotificationCategory category) {
        this.category = category;
    }

    public NotificationStatus getStatus() {
        return status;
    }

    public void setStatus(NotificationStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public List<Integer> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Integer> userIds) {
        this.userIds = userIds;
    }

}
