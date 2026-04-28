package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.PrescriptionRequest;
import com.example.pharmacy.dto.response.PrescriptionResponse;
import com.example.pharmacy.exception.AccessDeniedException;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.model.Role;
import com.example.pharmacy.model.User;
import com.example.pharmacy.repo.PrescriptionItemRepository;
import com.example.pharmacy.repo.PrescriptionRepo;
import com.example.pharmacy.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PrescriptionService {

    @Autowired
    PrescriptionItemRepository item_repo;

    @Autowired
    private PrescriptionRepo prescriptionRepo;

    @Autowired
    private UserRepo userRepo;

    public PrescriptionResponse createPrescription(Integer userId, PrescriptionRequest prescription) {

        if (userId == null || userId <= 0) {
            throw new BadRequestException("Invalid userId");
        }
        if (prescription == null) {
            throw new BadRequestException("Prescription payload is required");
        }

        User user = userRepo.findById(userId).orElse(null);
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        if (user.getRole() != Role.PHYSICIAN) {
            throw new AccessDeniedException("Only PHYSICIAN can create Prescription");
        }

        Prescription record = new Prescription();
        record.setStatus(prescription.getStatus());
        record.setPrescriptionId(prescription.getPrescriptionId());
        // If client did not provide createdDate, set now (does not change flow)
        record.setCreatedDate(prescription.getCreatedDate() != null ? prescription.getCreatedDate() : LocalDateTime.now());
        record.setPhysician(user);
        record.setPatientId(prescription.getPatientId());

        if (prescription.getItemIds() != null && !prescription.getItemIds().isEmpty()) {
            record.setItem(item_repo.findAllById(prescription.getItemIds()));
        }

        Prescription saved = prescriptionRepo.save(record);

        PrescriptionResponse response = new PrescriptionResponse();
        response.setCreatedDate(saved.getCreatedDate());
        response.setPrescriptionId(saved.getPrescriptionId());
        response.setStatus(saved.getStatus());
        response.setItemIds(saved.getItem());
        response.setPatientId(saved.getPatientId());
        response.setUser_id(saved.getPhysician().getUserID());
        return response;
    }

    public java.util.List<Prescription> getAllPrescriptions() {
        return prescriptionRepo.findAll();
    }

    public PrescriptionResponse getPrescriptionById(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException("Invalid prescription id");
        }

        Prescription saved = prescriptionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));

        PrescriptionResponse response = new PrescriptionResponse();
        response.setUser_id(saved.getPhysician().getUserID());
        response.setPrescriptionId(saved.getPrescriptionId());
        response.setStatus(saved.getStatus());
        response.setCreatedDate(saved.getCreatedDate());
        response.setItemIds(saved.getItem());
        response.setPatientId(saved.getPatientId());
        return response;
    }

    public String deletePrescription(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException("Invalid prescription id");
        }
        Prescription prescription = prescriptionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));

        prescriptionRepo.deleteById(id);
        return "Prescription deleted successfully";
    }
}