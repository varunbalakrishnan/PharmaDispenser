package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.DispenseRecordDTORequest;
import com.example.pharmacy.dto.response.DispenseRecordDTOLogResponse;
import com.example.pharmacy.dto.response.DispenseRecordDTOResponse;


import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.*;
import com.example.pharmacy.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;
import java.time.LocalDate;
import java.util.List;

@Service
public class DispenseRecordService {

    @Autowired
    UserRepo user_repo;

    @Autowired
    DispenseRepository dispense_repo;

    @Autowired
    PrescriptionRepo prescription_repo;


    // 1. View dispense records by date
    public List<DispenseRecordDTOLogResponse> viewDispenseRecordByDate(LocalDate date) {
        try {
            List<DispenseRecord> records = dispense_repo.findByDispensedDate(date);

            if (records == null || records.isEmpty()) {
                throw new ResourceNotFoundException("No dispense records found for date: " + date);
            }

            return records.stream()
                    .flatMap(record -> {
                        Prescription p = record.getPrescription();
                        if (p == null || p.getItem() == null || p.getItem().isEmpty()) {
                            return Stream.empty();
                        }

                        return p.getItem().stream().map(item ->
                                new DispenseRecordDTOLogResponse(
                                        item.getDrugObj() != null ? item.getDrugObj().getDrugId() : null,
                                        item.getDrugObj() != null ? item.getDrugObj().getBrandName() : null,
                                        item.getQuantity(),
                                        record.getDispensedDate()
                                )
                        );
                    })
                    .toList();

        } catch (ResourceNotFoundException e) {
            throw e;
        }
    }


    // 2. Create Dispense Record
    public DispenseRecordDTOResponse createDispenseRecord(DispenseRecordDTORequest record) {
        DispenseRecord obj = new DispenseRecord();
        obj.setDispensedDate(record.getDispensedDate());
        obj.setDispensedQuantity(record.getDispensedQuantity());

        // Fetch prescription
        Prescription pres = prescription_repo.findById(record.getPrescriptionId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Prescription not found with id: " + record.getPrescriptionId()));

        obj.setPrescription(pres);

        // Fetch user
        User user = user_repo.findById(record.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + record.getUserId()));

        obj.setUser(user);

        // Save record
        DispenseRecord saved = dispense_repo.save(obj);

        // Build response
        DispenseRecordDTOResponse response = new DispenseRecordDTOResponse();
        response.setDispensedDate(saved.getDispensedDate());
        response.setDispensedQuantity(saved.getDispensedQuantity());
        response.setPrescriptionId(saved.getPrescription().getPrescriptionId());
        response.setUserId(saved.getUser().getUserID());

        return response;
    }


    // 3. View single record
    public DispenseRecordDTOResponse viewDispenseRecord(int id) {
        DispenseRecord record = dispense_repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Dispense record not found with id: " + id));

        DispenseRecordDTOResponse response = new DispenseRecordDTOResponse();
        response.setDispensedDate(record.getDispensedDate());
        response.setDispensedQuantity(record.getDispensedQuantity());
        response.setPrescriptionId(record.getPrescription().getPrescriptionId());
        response.setUserId(record.getUser().getUserID());

        return response;
    }


    // 4. Update Dispense Record
    public DispenseRecordDTOResponse updateDispenseRecord(DispenseRecord record) {
        try {
            if (!dispense_repo.existsById(record.getDispenseId())) {
                throw new ResourceNotFoundException(
                        "Dispense record not found with id: " + record.getDispenseId());
            }

            DispenseRecord saved = dispense_repo.save(record);

            DispenseRecordDTOResponse response = new DispenseRecordDTOResponse();
            response.setDispensedDate(saved.getDispensedDate());
            response.setDispensedQuantity(saved.getDispensedQuantity());
            response.setPrescriptionId(saved.getPrescription().getPrescriptionId());
            response.setUserId(saved.getUser().getUserID());

            return response;

        } catch (ResourceNotFoundException e) {
            throw e;
        }
    }


    // 5. View all
    public List<DispenseRecord> viewAllDispenseRecord() {
        try {
            return dispense_repo.findAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch all dispense records");
        }
    }


    // 6. Delete by ID
    public void removeDispenseRecord(int id) {
        try {
            if (!dispense_repo.existsById(id)) {
                throw new ResourceNotFoundException("Dispense record not found with id: " + id);
            }
            dispense_repo.deleteById(id);

        } catch (ResourceNotFoundException e) {
            throw e;
        }
    }


    // 7. Delete all
    public void removeAllDispenseRecord() {
        try {
            dispense_repo.deleteAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to delete all dispense records");
        }
    }
}