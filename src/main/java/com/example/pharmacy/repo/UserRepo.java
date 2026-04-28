package com.example.pharmacy.repo;

import com.example.pharmacy.model.Role;
import com.example.pharmacy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    List<User> findByRole(Role role);
    long countByRole(Role role);

    // Added for JWT authentication
    java.util.Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}