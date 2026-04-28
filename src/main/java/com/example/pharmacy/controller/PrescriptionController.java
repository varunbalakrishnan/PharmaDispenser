package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.PrescriptionRequest;
import com.example.pharmacy.dto.response.PrescriptionResponse;
import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.service.PrescriptionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/PharmaDispense/Prescription")
@Validated
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping("/create/{userId}")
    public PrescriptionResponse createPrescription(
            @PathVariable @Min(value = 1, message = "userId must be positive") Integer userId,
            @Valid @RequestBody PrescriptionRequest prescription
    ) {
        return prescriptionService.createPrescription(userId, prescription);
    }

    @GetMapping("/viewById/{id}")
    public PrescriptionResponse getPrescriptionById(
            @PathVariable @Min(value = 1, message = "id must be positive") Long id
    ) {
        return prescriptionService.getPrescriptionById(id);
    }

    @GetMapping("/viewList")
    public List<Prescription> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    @DeleteMapping("/delete/{id}")
    public String deletePrescription(
            @PathVariable @Min(value = 1, message = "id must be positive") Long id
    ) {
        return prescriptionService.deletePrescription(id);
    }
}