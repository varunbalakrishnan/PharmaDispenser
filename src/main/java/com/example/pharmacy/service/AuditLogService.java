package com.example.pharmacy.service;
import java.util.*;
import com.example.pharmacy.model.AuditLog;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.AuditLogRepo;
import com.example.pharmacy.repo.UserRepo;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditLogService {
    @Autowired
    private AuditLogRepo auditLogRepo;
    @Autowired
    private UserRepo userRepo;

    public AuditLog createAuditLog(AuditLog log) {
        Integer userId=log.getUser().getUserID();
        User user =userRepo.findById(userId).orElse(null);
        log.setUser(user);
        return auditLogRepo.save(log);
    }
    public  AuditLog createAuditLogById(Integer userId,AuditLog log)
    {
        User user=userRepo.findById(userId).orElse(null);
        if(user==null)
        {
            throw new RuntimeException("User with ID"+userId+"does not exist");
        }
        log.setUser(user);
        return  auditLogRepo.save(log);
    }
    public List<AuditLog> createAuditLogs(List<AuditLog> logs) {
        return auditLogRepo.saveAll(logs);
    }
    public AuditLog getAuditLogsById(Integer id) {
        return auditLogRepo.findById(id).orElse(null);
    }
    public List<AuditLog> getAllAuditLogs() {
       return auditLogRepo.findAll();
    }

    public AuditLog updateAuditLog(Integer id, AuditLog log) {
        AuditLog existing =auditLogRepo.findById(id).orElse(null);
        if(existing!=null)
        {
            existing.setAction(log.getAction());
            existing.setResource(log.getResource());
            existing.setTimestamp(log.getTimestamp());
            existing.setMetadata(log.getMetadata());
            if(log.getUser()!=null) {
                Integer userId = log.getUser().getUserID();
                User user = userRepo.findById(userId).orElse(null);
                existing.setUser(user);
            }
            return auditLogRepo.save(existing);
        }
        return null;
    }
    public List<AuditLog> postmultiLog(Integer userId,List<AuditLog> logs)
    {
        User user=userRepo.findById(userId).orElse(null);
        if(user==null)
        {
            throw new RuntimeException("User not found with ID"+userId);
        }
        for(AuditLog log:logs)
        {
            log.setUser(user);
        }
        return auditLogRepo.saveAll(logs);
    }
    public String deleteUserAndLog(Integer id){
        auditLogRepo.deleteById(id);
        return "AuditLog deleted successfully";
    }
    public String deleteAuditDetails(Integer auditId)
    {
        AuditLog log=auditLogRepo.findById(auditId).orElse(null);
        if(log!=null)
        {
            auditLogRepo.deleteById(auditId);
            return "Audit log deleted successfully";
        }
        return "AuditLog not found";
    }
    public String deleteAllAuditLogs()
    {
        auditLogRepo.deleteAll();
        return "All AuditLogs deleted";
    }

    public List<AuditLog> getAuditLogsByUserId(Integer userId) {
        List<AuditLog> allLogs=auditLogRepo.findAll();
        List<AuditLog> result=new ArrayList<>();
        for (AuditLog log:allLogs)
        {
            if (log.getUser()!=null && log.getUser().getUserID()==userId)
            {
                result.add(log);
            }
        }
        return  result;
    }
}
