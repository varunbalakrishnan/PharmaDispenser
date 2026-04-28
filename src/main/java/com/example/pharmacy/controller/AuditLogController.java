package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.AuditLogRequest;
import com.example.pharmacy.dto.response.AuditLogResponse;
import com.example.pharmacy.model.AuditLog;
import com.example.pharmacy.model.User;
import com.example.pharmacy.service.AuditLogService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/PharmaDispense/AuditLogs") // END POINT CHANGE!
@Validated
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    // ----------------------
    // CREATE (with nested user or userId in body)
    // ----------------------
    @PostMapping("/create")
    public AuditLogResponse createAuditLog(@Valid @RequestBody AuditLogRequest request) {
        AuditLog toCreate = toEntityForBodyBoundUser(request);
        AuditLog saved = auditLogService.createAuditLog(toCreate); // service logic unchanged
        return toResponse(saved);
    }

    // ----------------------
    // CREATE by path userId (service resolves user)
    // ----------------------
    @PostMapping("/create/{userId}")
    public AuditLogResponse createAuditLogById(
            @PathVariable @Min(value = 1, message = "userId must be positive") Integer userId,
            @Valid @RequestBody AuditLogRequest request
    ) {
        // For this endpoint, service sets the user using the path variable.
        // We pass an entity WITHOUT forcing a user to keep the original logic.
        AuditLog toCreate = toEntityWithoutUser(request);
        AuditLog saved = auditLogService.createAuditLogById(userId, toCreate);
        return toResponse(saved);
    }

    // ----------------------
    // BATCH CREATE (body carries user or userId for each item)
    // ----------------------
    @PostMapping("/createAll")
    public List<AuditLogResponse> createAuditLogs(@Valid @RequestBody List<@Valid AuditLogRequest> requests) {
        List<AuditLog> entities = new ArrayList<>(requests.size());
        for (AuditLogRequest req : requests) {
            entities.add(toEntityForBodyBoundUser(req));
        }
        List<AuditLog> saved = auditLogService.createAuditLogs(entities);
        return saved.stream().map(this::toResponse).collect(Collectors.toList());
    }

    // ----------------------
    // BATCH CREATE tying all to path userId (service sets user)
    // ----------------------
    @PostMapping("/createList/{userId}")
    public List<AuditLogResponse> postmultiLog(
            @PathVariable @Min(value = 1, message = "userId must be positive") Integer userId,
            @Valid @RequestBody List<@Valid AuditLogRequest> requests
    ) {
        // Keep logic: service assigns the same user to all logs using the path userId
        List<AuditLog> entities = requests.stream()
                .map(this::toEntityWithoutUser)
                .collect(Collectors.toList());
        List<AuditLog> saved = auditLogService.postmultiLog(userId, entities);
        return saved.stream().map(this::toResponse).collect(Collectors.toList());
    }

    // ----------------------
    // READ ALL
    // ----------------------
    @GetMapping("/viewList")
    public List<AuditLogResponse> getAllAuditLogs() {
        return auditLogService.getAllAuditLogs()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ----------------------
    // READ BY ID
    // ----------------------
    @GetMapping("/viewById/{id}")
    public AuditLogResponse getAuditLogsById(
            @PathVariable @Min(value = 1, message = "id must be positive") Integer id
    ) {
        AuditLog log = auditLogService.getAuditLogsById(id);
        return toResponse(log);
    }

    // ----------------------
    // READ BY USER ID
    // ----------------------
    @GetMapping("/LogList/user/{userId}")
    public List<AuditLogResponse> getAuditLogsByUserId(
            @PathVariable @Min(value = 1, message = "userId must be positive") Integer userId
    ) {
        return auditLogService.getAuditLogsByUserId(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ----------------------
    // UPDATE (service merges into existing)
    // ----------------------
    @PutMapping("/update/{id}")
    public AuditLogResponse updateAuditLog(
            @PathVariable @Min(value = 1, message = "id must be positive") Integer id,
            @Valid @RequestBody AuditLogRequest request
    ) {
        AuditLog patch = toEntityForOptionalUser(request);
        AuditLog saved = auditLogService.updateAuditLog(id, patch);
        return toResponse(saved);
    }

    // ----------------------
    // DELETE (stay as String to preserve logic & output)
    // ----------------------
    @DeleteMapping("/removeByUserId/{id}")
    public String deleteUserAndLog(
            @PathVariable @Min(value = 1, message = "id must be positive") Integer id
    ) {
        auditLogService.deleteUserAndLog(id);
        return "AuditLog deleted";
    }

    @DeleteMapping("/removeAll")
    public String deleteAllAuditLogs() {
        return auditLogService.deleteAllAuditLogs();
    }

    @DeleteMapping("/removeById/{auditId}")
    public String deleteAuditDetails(
            @PathVariable @Min(value = 1, message = "auditId must be positive") Integer auditId
    ) {
        return auditLogService.deleteAuditDetails(auditId);
    }

    // =================================================================
    // MAPPERS (kept inside controller to avoid changing your service)
    // =================================================================

    /**
     * Used when the request body is responsible for conveying user (nested user or flat userId).
     * This ensures service.createAuditLog(log) can read log.getUser().getUserID().
     */
    private AuditLog toEntityForBodyBoundUser(AuditLogRequest req) {
        AuditLog e = new AuditLog();
        // Resolve user from either nested 'user.userID' or flat 'userId'
        Integer userId = null;
        if (req.getUser() != null && req.getUser().getUserID() != null) {
            userId = req.getUser().getUserID();
        } else if (req.getUserId() != null) {
            userId = req.getUserId();
        }
        if (userId != null) {
            User u = new User();
            u.setUserID(userId);
            e.setUser(u);
        } else {
            e.setUser(null); // keep behavior if caller omitted user; service may NPE as per existing logic
        }
        e.setAction(req.getAction());
        e.setResource(req.getResource());
        e.setTimestamp(req.getTimestamp());
        e.setMetadata(req.getMetadata());
        return e;
    }

    /**
     * Used when service will set the user via path variable (createById / postmultiLog).
     * Do not set user here to preserve original service logic.
     */
    private AuditLog toEntityWithoutUser(AuditLogRequest req) {
        AuditLog e = new AuditLog();
        e.setUser(null);
        e.setAction(req.getAction());
        e.setResource(req.getResource());
        e.setTimestamp(req.getTimestamp());
        e.setMetadata(req.getMetadata());
        return e;
    }

    /**
     * For update: allow optional user change if provided in body; otherwise leave it null.
     * Service will check and only set when present, preserving logic.
     */
    private AuditLog toEntityForOptionalUser(AuditLogRequest req) {
        AuditLog e = new AuditLog();
        // Only set user if present; service checks `if (log.getUser() != null) {...}`
        Integer userId = null;
        if (req.getUser() != null && req.getUser().getUserID() != null) {
            userId = req.getUser().getUserID();
        } else if (req.getUserId() != null) {
            userId = req.getUserId();
        }
        if (userId != null) {
            User u = new User();
            u.setUserID(userId);
            e.setUser(u);
        }
        e.setAction(req.getAction());
        e.setResource(req.getResource());
        e.setTimestamp(req.getTimestamp());
        e.setMetadata(req.getMetadata());
        return e;
    }

    private AuditLogResponse toResponse(AuditLog e) {
        if (e == null) return null;
        AuditLogResponse res = new AuditLogResponse();
        res.setAuditID(e.getAuditID());
        res.setAction(e.getAction());
        res.setResource(e.getResource());
        res.setTimestamp(e.getTimestamp());
        res.setMetadata(e.getMetadata());
        if (e.getUser() != null) {
            res.setUserId(e.getUser().getUserID());
        }
        return res;
    }
}
