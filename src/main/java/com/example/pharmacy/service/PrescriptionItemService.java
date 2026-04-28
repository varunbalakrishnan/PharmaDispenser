package com.example.pharmacy.service;

import com.example.pharmacy.dto.response.PrescriptionItemResponsedto;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.mapper.PrescriptionItemMapper;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.model.PrescriptionItem;
import com.example.pharmacy.repo.DrugRepository;
import com.example.pharmacy.repo.PrescriptionItemRepository;
import com.example.pharmacy.repo.PrescriptionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrescriptionItemService {

    @Autowired
    private PrescriptionItemRepository prescriptionItemRepository;

    @Autowired
    private PrescriptionRepo prescriptionRepository;

    @Autowired
    private DrugRepository drugRepository;

    @Autowired
    private PrescriptionItemMapper prescriptionItemMapper;

    public PrescriptionItemResponsedto createPrescriptionItem(PrescriptionItem dto) {
        // 1. Check and fetch Prescription
        if (dto.getPrescription() == null || dto.getPrescription().getPrescriptionId() == null) {
            throw new BadRequestException("prescriptionId is missing in JSON");
        }
        Prescription prescription = prescriptionRepository
                .findById(dto.getPrescription().getPrescriptionId())
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));

        // 2. Check and fetch Drug
        if (dto.getDrugObj() == null || dto.getDrugObj().getDrugId() == null) {
            throw new BadRequestException("drugObj.drugId is missing in JSON");
        }
        Drug drug = drugRepository
                .findById(dto.getDrugObj().getDrugId())
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found"));

        // 3. Map DTO -> Entity
        PrescriptionItem prescriptionItem = prescriptionItemMapper.toEntity(dto, drug, prescription);

        // 4. Add item to prescription list
        List<PrescriptionItem> list = prescription.getItem();
        if (list == null) list = new ArrayList<>();
        list.add(prescriptionItem);

        // 5. Set relationships (same as original)
        prescriptionItem.setPrescription(prescription);
        prescriptionItem.setDrugObj(drug);
        prescription.setItem(list);

        // 6. Save and map to response DTO
        PrescriptionItem saved = prescriptionItemRepository.save(prescriptionItem);
        return prescriptionItemMapper.toResponse(saved);
    }

    public List<PrescriptionItemResponsedto> getAllPrescriptionItem(){
        return prescriptionItemRepository.findAll()
                .stream()
                .map(prescriptionItemMapper::toResponse)
                .collect(Collectors.toList());
    }

    public PrescriptionItemResponsedto getPrescriptionItemById(Long id){
        // Option A (consistent error handling – recommended):
        return prescriptionItemRepository.findById(id)
                .map(prescriptionItemMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PrescriptionItem not found: " + id));


    }

    public List<PrescriptionItemResponsedto> getPrescriptionItemsByPrescriptionId(Long prescriptionId) {

        prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));

        return prescriptionItemRepository.findAllByPrescriptionId(prescriptionId)
                .stream()
                .map(prescriptionItemMapper::toResponse)
                .collect(java.util.stream.Collectors.toList());
    }

    public PrescriptionItemResponsedto updatePrescriptionById(Long id, PrescriptionItem dto){
        PrescriptionItem existing = prescriptionItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PrescriptionItem not found: " + id));

        existing.setDose(dto.getDose());
        existing.setDurationDays(dto.getDurationDays());
        existing.setFrequency(dto.getFrequency());
        existing.setQuantity(dto.getQuantity());

        PrescriptionItem saved = prescriptionItemRepository.save(existing);
        return prescriptionItemMapper.toResponse(saved);
    }

    public void deleteAllPrescriptionItem(){
        prescriptionItemRepository.deleteAll();
    }
}