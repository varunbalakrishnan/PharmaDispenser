package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.UserRequest;
import com.example.pharmacy.dto.response.UserResponse;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.Role;
import com.example.pharmacy.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/PharmaDispense/User")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public UserResponse createUser(@Valid @RequestBody UserRequest user) {
        return userService.createUser(user);
    }

    @PostMapping("/create/All")
    public List<UserResponse> createUsers(@Valid @RequestBody List<@Valid UserRequest> users) {
        return userService.createUsers(users);
    }

    @GetMapping("/view/{id}")
    public UserResponse getUserById(@PathVariable Integer id) {
        UserResponse res = userService.getUserById(id);
        if (res == null) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        return res;
    }

    @GetMapping("/viewList")
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/viewRole/{role}")
    public List<UserResponse> getUserByRole(@PathVariable Role role) {
        return userService.getUsersByRole(role);
    }

    // (Your commented update/delete endpoints can be re-enabled similarly, using @Valid when needed.)
}