/*package com.example.pharmacy;

import com.example.pharmacy.model.AuditLog;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.AuditLogRepo;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * AuditAspect — automatically saves audit log entries to the database
 * whenever important actions happen in the system.
 *
 * This works using Spring AOP (Aspect Oriented Programming):
 * — You don't need to touch any existing service code.
 * — This aspect "watches" methods and saves a record after they succeed.
 *
 * What gets tracked:
 *  • Login  (AuthService.login)
 *  • User created (AuthService.register)
 *  • Drug created, updated, deleted (DrugService)
 *  • Prescription created (PrescriptionService)
 *  • Dispense record created (DispenseRecordService)
 *  • Vendor created/updated (VendorService)
 *  • Inventory item changes (InventoryItemService)
 *  • Verification created (VerificationService)
 *
 * Runs @Async so it never slows down the main request.
 *//* remove this
@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogRepo auditLogRepo;
    //new line for userid
    private final com.example.pharmacy.repo.UserRepo userRepo;

    // ── Login ─────────────────────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.AuthService.login(..))",
        returning = "result"
    )
    @Async
    public void onLogin(JoinPoint jp, Object result) {
        saveLog("LOGIN", "Auth", "User logged in", null);
    }

    // ── Register (new user created) ───────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.AuthService.register(..))",
        returning = "result"
    )
    @Async
    public void onRegister(JoinPoint jp, Object result) {
        saveLog("REGISTER", "Auth", "New user registered", currentUser());
    }

    // ── Drug created ──────────────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.DrugService.createdrug(..))" +
                   " || execution(* com.example.pharmacy.service.DrugService.createdrugs(..))",
        returning = "result"
    )
    @Async
    public void onDrugCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "Drug", "Drug created", currentUser());
    }

    // ── Drug updated ──────────────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.DrugService.updatedrug(..))",
        returning = "result"
    )
    @Async
    public void onDrugUpdate(JoinPoint jp, Object result) {
        saveLog("UPDATE", "Drug", "Drug updated", currentUser());
    }

    // ── Drug deleted ──────────────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.DrugService.deleteDrugById(..))" +
                   " || execution(* com.example.pharmacy.service.DrugService.deleteAll(..))",
        returning = "result"
    )
    @Async
    public void onDrugDelete(JoinPoint jp, Object result) {
        saveLog("DELETE", "Drug", "Drug deleted", currentUser());
    }

    // ── Prescription created ──────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.PrescriptionService.create*(..))",
        returning = "result"
    )
    @Async
    public void onPrescriptionCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "Prescription", "Prescription created", currentUser());
    }

    // ── Dispense record created ───────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.DispenseRecordService.create*(..))",
        returning = "result"
    )
    @Async
    public void onDispense(JoinPoint jp, Object result) {
        saveLog("DISPENSE", "DispenseRecord", "Medication dispensed", currentUser());
    }

    // ── Vendor created / updated ──────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.VendorService.createVendor(..))" +
                   " || execution(* com.example.pharmacy.service.VendorService.updateVendor(..))",
        returning = "result"
    )
    @Async
    public void onVendorChange(JoinPoint jp, Object result) {
        String action = jp.getSignature().getName().startsWith("create") ? "CREATE" : "UPDATE";
        saveLog(action, "Vendor", "Vendor " + action.toLowerCase() + "d", currentUser());
    }

    // ── Inventory item created / updated ──────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.InventoryItemService.create*(..))" +
                   " || execution(* com.example.pharmacy.service.InventoryItemService.update*(..))",
        returning = "result"
    )
    @Async
    public void onInventoryChange(JoinPoint jp, Object result) {
        String action = jp.getSignature().getName().startsWith("create") ? "CREATE" : "UPDATE";
        saveLog(action, "InventoryItem", "Inventory item " + action.toLowerCase() + "d", currentUser());
    }

    // ── Verification created ──────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.VerificationService.create*(..))" +
                   " || execution(* com.example.pharmacy.service.VerificationService.verify*(..))",
        returning = "result"
    )
    @Async
    public void onVerification(JoinPoint jp, Object result) {
        saveLog("VERIFY", "Verification", "Prescription verified", currentUser());
    }

    // ── User management ───────────────────────────────────────────────────────
    @AfterReturning(
        pointcut = "execution(* com.example.pharmacy.service.UserService.createUser(..))" +
                   " || execution(* com.example.pharmacy.service.UserService.createUsers(..))",
        returning = "result"
    )
    @Async
    public void onUserCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "User", "User created via UserService", currentUser());
    }*/

    // ── Helper: get currently logged-in user from Security context ────────────
    /*private User currentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof User) {
                return (User) auth.getPrincipal();
            }
        } catch (Exception ignored) {}
        return null;
    }*//* hereeeeeeeeeeeeeeeeee
    private User currentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated()) return null;
            Object principal = auth.getPrincipal();
            if(principal instanceof User){
                return (User) principal;
            }
            //Fallback: load user by email from repo
            if(principal instanceof org.springframework.security.core.userdetails.UserDetails){
                String email = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
                return userRepo.findByEmail(email).orElse(null);
            }
        } catch (Exception ignored) {}
        return null;
    }

    // ── Helper: save the log entry ────────────────────────────────────────────
    private void saveLog(String action, String resource, String metadata, User user) {
        try {
            AuditLog log = new AuditLog();
            log.setAction(action);
            log.setResource(resource);
            log.setMetadata(metadata);
            log.setTimestamp(LocalDateTime.now());
            log.setUser(user);
            auditLogRepo.save(log);
        } catch (Exception ex) {
            // Never let audit logging break the main request
        }
    }
} */
package com.example.pharmacy;

import com.example.pharmacy.model.AuditLog;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.AuditLogRepo;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * AuditAspect — automatically saves audit log entries to the database
 * whenever important actions happen in the system.
 *
 * This works using Spring AOP (Aspect Oriented Programming):
 * — You don't need to touch any existing service code.
 * — This aspect "watches" methods and saves a record after they succeed.
 *
 * What gets tracked:
 *  • Login  (AuthService.login)
 *  • User created (AuthService.register)
 *  • Drug created, updated, deleted (DrugService)
 *  • Prescription created (PrescriptionService)
 *  • Dispense record created (DispenseRecordService)
 *  • Vendor created/updated (VendorService)
 *  • Inventory item changes (InventoryItemService)
 *  • Verification created (VerificationService)
 *
 * Runs @Async so it never slows down the main request.
 */
@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogRepo auditLogRepo;
    //new line for userid
    private final com.example.pharmacy.repo.UserRepo userRepo;

    // ── Login ─────────────────────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.AuthService.login(..))",
            returning = "result"
    )
    //@Async
    public void onLogin(JoinPoint jp, Object result) {
        saveLog("LOGIN", "Auth", "User logged in", null);
    }

    // ── Register (new user created) ───────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.AuthService.register(..))",
            returning = "result"
    )
    //@Async
    public void onRegister(JoinPoint jp, Object result) {
        saveLog("REGISTER", "Auth", "New user registered", currentUser());
    }

    // ── Drug created ──────────────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.DrugService.createdrug(..))" +
                    " || execution(* com.example.pharmacy.service.DrugService.createdrugs(..))",
            returning = "result"
    )
    //@Async
    public void onDrugCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "Drug", "Drug created", currentUser());
    }

    // ── Drug updated ──────────────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.DrugService.updatedrug(..))",
            returning = "result"
    )
    //@Async
    public void onDrugUpdate(JoinPoint jp, Object result) {
        saveLog("UPDATE", "Drug", "Drug updated", currentUser());
    }

    // ── Drug deleted ──────────────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.DrugService.deleteDrugById(..))" +
                    " || execution(* com.example.pharmacy.service.DrugService.deleteAll(..))",
            returning = "result"
    )
    //@Async
    public void onDrugDelete(JoinPoint jp, Object result) {
        saveLog("DELETE", "Drug", "Drug deleted", currentUser());
    }

    // ── Prescription created ──────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.PrescriptionService.create*(..))",
            returning = "result"
    )
    //@Async
    public void onPrescriptionCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "Prescription", "Prescription created", currentUser());
    }

    // ── Dispense record created ───────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.DispenseRecordService.create*(..))",
            returning = "result"
    )
    //@Async
    public void onDispense(JoinPoint jp, Object result) {
        saveLog("DISPENSE", "DispenseRecord", "Medication dispensed", currentUser());
    }

    // ── Vendor created / updated ──────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.VendorService.createVendor(..))" +
                    " || execution(* com.example.pharmacy.service.VendorService.updateVendor(..))",
            returning = "result"
    )
    //@Async
    public void onVendorChange(JoinPoint jp, Object result) {
        String action = jp.getSignature().getName().startsWith("create") ? "CREATE" : "UPDATE";
        saveLog(action, "Vendor", "Vendor " + action.toLowerCase() + "d", currentUser());
    }

    // ── Inventory item created / updated ──────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.InventoryItemService.create*(..))" +
                    " || execution(* com.example.pharmacy.service.InventoryItemService.update*(..))",
            returning = "result"
    )
    //@Async
    public void onInventoryChange(JoinPoint jp, Object result) {
        String action = jp.getSignature().getName().startsWith("create") ? "CREATE" : "UPDATE";
        saveLog(action, "InventoryItem", "Inventory item " + action.toLowerCase() + "d", currentUser());
    }

    // ── Verification created ──────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.VerificationService.create*(..))" +
                    " || execution(* com.example.pharmacy.service.VerificationService.verify*(..))",
            returning = "result"
    )
    //@Async
    public void onVerification(JoinPoint jp, Object result) {
        saveLog("VERIFY", "Verification", "Prescription verified", currentUser());
    }

    // ── User management ───────────────────────────────────────────────────────
    @AfterReturning(
            pointcut = "execution(* com.example.pharmacy.service.UserService.createUser(..))" +
                    " || execution(* com.example.pharmacy.service.UserService.createUsers(..))",
            returning = "result"
    )
    //@Async
    public void onUserCreate(JoinPoint jp, Object result) {
        saveLog("CREATE", "User", "User created via UserService", currentUser());
    }

    // ── Helper: get currently logged-in user from Security context ────────────
    /*private User currentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof User) {
                return (User) auth.getPrincipal();
            }
        } catch (Exception ignored) {}
        return null;
    }*/
    /*private User currentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated()) return null;
            Object principal = auth.getPrincipal();
            if(principal instanceof User){
                return (User) principal;
            }
            //Fallback: load user by email from repo
            if(principal instanceof org.springframework.security.core.userdetails.UserDetails){
                String email = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
                return userRepo.findByEmail(email).orElse(null);
            }
        } catch (Exception ignored) {}
        return null;
    }*/
    private User currentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated()) return null;
            String email = auth.getName(); // always returns the email/username string
            return userRepo.findByEmail(email).orElse(null);
        } catch (Exception ignored) {}
        return null;
    }

    // ── Helper: save the log entry ────────────────────────────────────────────
    private void saveLog(String action, String resource, String metadata, User user) {
        try {
            AuditLog log = new AuditLog();
            log.setAction(action);
            log.setResource(resource);
            log.setMetadata(metadata);
            log.setTimestamp(LocalDateTime.now());
            log.setUser(user);
            auditLogRepo.save(log);
        } catch (Exception ex) {
            // Never let audit logging break the main request
        }
    }
}
