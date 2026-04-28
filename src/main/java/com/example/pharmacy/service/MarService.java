package com.example.pharmacy.service;
import com.example.pharmacy.dto.request.MarDTORequest;
import com.example.pharmacy.dto.response.MarDTOResponse;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.exception.DatabaseOperationException;
import com.example.pharmacy.repo.*;
import com.example.pharmacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarService {
    @Autowired
    UserRepo user_repo;
    @Autowired
    DrugRepo drug_repo;
    @Autowired
    marRepository marRepo;
    public MarDTOResponse create(MarDTORequest request) {
        try {
            MAR mar = new MAR();

            // Nurse Check
            User nurse = user_repo.findById(request.getNurseId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Nurse not found with id: " + request.getNurseId()));
            mar.setNurse(nurse);
            mar.setDose(request.getDose());
            // Drug Check
            Drug drug = drug_repo.findById(request.getDrugId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Drug not found with id: " + request.getDrugId()));
            mar.setDrug(drug);
            mar.setStatus(request.getStatus());
            // Validate Patient
            mar.setPatientName(request.getPatientName());
            mar.setAdministeredTime(request.getAdministeredTime());
            mar.setScheduledTime(request.getScheduledTime());
            // Save
            MAR saved = marRepo.save(mar);
            // Response mapping
            MarDTOResponse response = new MarDTOResponse();
            response.setMARID(saved.getMARID());
            response.setDose(saved.getDose());
            response.setNurseId(saved.getNurse().getUserID());
            response.setDrugId(saved.getDrug().getDrugId());
            response.setStatus(saved.getStatus());
            response.setPatientName(saved.getPatientName());
            response.setScheduledTime(saved.getScheduledTime());
            response.setAdministeredTime(saved.getAdministeredTime());
            return response;
        } catch (Exception e) {
            System.out.print(e+"Mar created");
            throw new BadRequestException("Failed to create MAR record");
        }
    }
    public List<MAR> read() {
        try {
            return marRepo.findAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch MAR records");
        }
    }
    public void deleteById(int id) {
        try {
            marRepo.deleteById(id);
        } catch (Exception e) {
            throw new ResourceNotFoundException("Failed to delete MAR record");
        }
    }
}