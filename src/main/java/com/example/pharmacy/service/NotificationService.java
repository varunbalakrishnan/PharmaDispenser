package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.NotificationDTORequest;
import com.example.pharmacy.dto.response.NotificationDTOResponse;
import com.example.pharmacy.exception.BadRequestException;

import com.example.pharmacy.exception.DatabaseOperationException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.Notification;
import com.example.pharmacy.model.NotificationCategory;
import com.example.pharmacy.model.NotificationStatus;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.NotificationRepository;
import com.example.pharmacy.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    UserRepo user_repo;

    @Autowired
    NotificationRepository repo;

    // Create notification
    public NotificationDTOResponse createNotification(NotificationDTORequest request) {
        try {
            List<User> users = user_repo.findAllById(request.getUserIds());


            if (request.getMessage() == null || request.getMessage().isBlank()) {
                throw new BadRequestException("Message cannot be empty.");
            }

            if (request.getUserIds() == null || request.getUserIds().isEmpty()) {
                throw new BadRequestException("UserIds cannot be empty.");
            }

            Notification notification = new Notification();
            notification.setMessage(request.getMessage());
            notification.setStatus(request.getStatus());
            notification.setCategory(request.getCategory());
            notification.setCreateDate(request.getCreationDate());
            notification.setUserList(users);

            Notification saved = repo.save(notification);

            NotificationDTOResponse response = new NotificationDTOResponse();
            response.setId(saved.getNotificationId());
            response.setStatus(saved.getStatus());
            response.setCategory(saved.getCategory());
            response.setCreationDate(saved.getCreateDate());
            response.setMessage(saved.getMessage());
            response.setUserIds(saved.getUserList());

            return response;

        } catch (Exception e) {
            throw new BadRequestException("Failed to create Notification"); // pass through
        }
    }

    // Get single notification
    public NotificationDTOResponse getNotification(Long id) {
        try {
            Notification obj = repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Notification not found: " + id));

            NotificationDTOResponse response = new NotificationDTOResponse();
            response.setId(obj.getNotificationId());
            response.setStatus(obj.getStatus());
            response.setCategory(obj.getCategory());
            response.setCreationDate(obj.getCreateDate());
            response.setMessage(obj.getMessage());
            response.setUserIds(obj.getUserList());

            return response;

        } catch (Exception e) {
            throw new ResourceNotFoundException("Failed to Fetch Notification");
        }
    }

    public List<Notification> getNotfications() {
        try {
            return repo.findAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to load notifications");
        }
    }

    public List<Notification> findByCategory(NotificationCategory category) {
        try {
            return repo.findByCategory(category);
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch by category");
        }
    }

    public List<Notification> findByStatus(NotificationStatus status) {
        try {
            return repo.findByStatus(status);
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch by status");
        }
    }

    public void deleteAllNotification() {
        try {
            repo.deleteAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to delete notifications");
        }
    }
}
