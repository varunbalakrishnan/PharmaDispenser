package com.example.pharmacy.repo;

import com.example.pharmacy.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepo extends JpaRepository<AuditLog,Integer> {
  //  List<AuditLog> findByUserUserId(Integer userId);

    // Added for auto audit logging lookup
    List<AuditLog> findByUser_UserID(Integer userId);
}
