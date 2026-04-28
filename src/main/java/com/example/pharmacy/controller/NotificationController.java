package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.NotificationDTORequest;
import com.example.pharmacy.dto.response.NotificationDTOResponse;
import com.example.pharmacy.model.Notification;
import com.example.pharmacy.model.NotificationCategory;
import com.example.pharmacy.model.NotificationStatus;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.pharmacy.service.NotificationService;

import java.util.*;

@RequestMapping("/PharmaDispense/Notification")
@RestController
public class NotificationController {

    @Autowired
    NotificationService service;

    //-----------------FOR EVERY ACTION BY AN USER, IT WILL CREATE NOTIFICATION----------
    @PostMapping("/create")
    public ResponseEntity<NotificationDTOResponse> createNotification(@Valid  @RequestBody NotificationDTORequest notification){
        NotificationDTOResponse body = service.createNotification(notification);
        return  ResponseEntity.ok(body);
    }

    //--------------------ALL NOTIFICATIONS SHOWN TO ADMIN------------------------------------
    @GetMapping("/viewList")
    public ResponseEntity<List<Notification>> getNotifications(){
        List<Notification> body = service.getNotfications();
        return ResponseEntity.ok(body);
    }

    //------------BASED ON CATEGORY, NOTIFICATIONS SHOWS FOR EACH ROLES--------------------
    @GetMapping("/viewBy/category/{category}")
    public ResponseEntity<List<Notification>> viewByCategory(@PathVariable NotificationCategory category){
        List<Notification> body = service.findByCategory(category);
        return ResponseEntity.ok(body);
    }

    //----------------BASED ON STATUS, NOTIFICATIONS SHOWS FOR EACH ROLES------------------------
    @GetMapping("/viewBy/status/{status}")
    public ResponseEntity<List<Notification>> viewByStatus(@PathVariable NotificationStatus status){
        List<Notification> body = service.findByStatus(status);
        return ResponseEntity.ok(body);
    }

    //----------------USER VIEWS THE PARTICULAR NOTIFICATION IN DETAIL------------------
    @GetMapping("/view/{id}")
    public ResponseEntity<NotificationDTOResponse> getNotification(@PathVariable Long id){
        NotificationDTOResponse body = service.getNotification(id);
        return ResponseEntity.ok(body);
    }

    //-------------------ADMIN CLEARS THE NOTIFICATIONS---------------------------------------
    @DeleteMapping("/removeNotificationList")
    public ResponseEntity<Void> removeNotificationList(){
        service.deleteAllNotification();
        return ResponseEntity.noContent().build();
    }

}
