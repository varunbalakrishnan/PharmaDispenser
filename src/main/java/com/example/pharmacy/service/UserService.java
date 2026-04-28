package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.UserRequest;
import com.example.pharmacy.dto.response.UserResponse;
import com.example.pharmacy.model.Role;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());

        User saved = userRepo.save(user);
        return toResponse(saved);
    }

    public List<UserResponse> createUsers(List<UserRequest> requests) {
        List<UserRequest> safe = (requests == null) ? Collections.emptyList() : requests;

        List<User> toSave = safe.stream().map(req -> {
            User u = new User();
            u.setName(req.getName());
            u.setEmail(req.getEmail());
            u.setPhone(req.getPhone());
            u.setRole(req.getRole());
            return u;
        }).collect(Collectors.toList());

        List<User> saved = userRepo.saveAll(toSave);
        return saved.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public UserResponse getUserById(Integer id) {
        Optional<User> opt = userRepo.findById(id);
        return opt.map(this::toResponse).orElse(null);
    }

    public List<UserResponse> getAllUsers() {
        return userRepo.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<UserResponse> getUsersByRole(Role role) {
        return userRepo.findByRole(role).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public long getTotalUsers() {
        return userRepo.count();
    }

    public void deleteAllUsers() {
        userRepo.deleteAll();
    }

    private UserResponse toResponse(User u) {
        UserResponse res = new UserResponse();
        res.setUserId(u.getUserID());
        res.setName(u.getName());
        res.setEmail(u.getEmail());
        res.setPhone(u.getPhone());
        res.setRole(u.getRole());
        return res;
    }
}