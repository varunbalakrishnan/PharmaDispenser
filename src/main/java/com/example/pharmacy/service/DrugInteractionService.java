package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.DrugInteractionRequestDto;
import com.example.pharmacy.dto.response.DrugInteractionResponseDto;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.NotFoundException;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.DrugInteraction;
import com.example.pharmacy.repo.DrugInteractionRepo;
import com.example.pharmacy.repo.DrugRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DrugInteractionService {

    @Autowired
    DrugInteractionRepo drugInteractionRepo;

    @Autowired
    DrugRepo drugrepo;

    // CREATE
    public DrugInteractionResponseDto createInteraction(DrugInteractionRequestDto interactionDto) {
        if (interactionDto == null) {
            throw new BadRequestException("Request body is required");
        }
        if (interactionDto.getDrug_id() != null && interactionDto.getInteractingdrug_id() != null
                && interactionDto.getDrug_id().equals(interactionDto.getInteractingdrug_id())) {
            throw new BadRequestException("drug_id and interactingdrug_id cannot be the same");
        }

        Drug mainDrug = drugrepo.findById(interactionDto.getDrug_id())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + interactionDto.getDrug_id()));
        Drug interactingDrug = drugrepo.findById(interactionDto.getInteractingdrug_id())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + interactionDto.getInteractingdrug_id()));

        DrugInteraction drugInteraction = new DrugInteraction();
        drugInteraction.setDrug(mainDrug);
        drugInteraction.setInteractingdrug(interactingDrug);
        drugInteraction.setSeverity(interactionDto.getSeverity());
        drugInteraction.setDescription(interactionDto.getDescription());

        DrugInteraction save = drugInteractionRepo.save(drugInteraction);

        DrugInteractionResponseDto response = new DrugInteractionResponseDto();
        response.setInteractionID(save.getInteractionID());
        response.setDrug_id(save.getDrug().getDrugId());
        response.setInteractingdrug_id(save.getInteractingdrug().getDrugId());
        response.setSeverity(save.getSeverity());
        response.setDescription(save.getDescription());

        return response;
    }

    // GET BY ID
    public DrugInteractionResponseDto getInteractionById(Long id) {
        if (id == null) throw new BadRequestException("id is required");

        DrugInteraction save = drugInteractionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("DrugInteraction not found: " + id));

        DrugInteractionResponseDto response = new DrugInteractionResponseDto();
        response.setInteractionID(save.getInteractionID());
        response.setDrug_id(save.getDrug().getDrugId());
        response.setInteractingdrug_id(save.getInteractingdrug().getDrugId());
        response.setSeverity(save.getSeverity());
        response.setDescription(save.getDescription());

        return response;
    }

    // GET ALL
    public List<DrugInteractionResponseDto> getAll() {
        List<DrugInteraction> list = drugInteractionRepo.findAll();
        List<DrugInteractionResponseDto> responseList = new ArrayList<>();

        for (DrugInteraction save : list) {
            DrugInteractionResponseDto dto = new DrugInteractionResponseDto();
            dto.setInteractionID(save.getInteractionID());
            dto.setDrug_id(save.getDrug().getDrugId());
            dto.setInteractingdrug_id(save.getInteractingdrug().getDrugId());
            dto.setSeverity(save.getSeverity());
            dto.setDescription(save.getDescription());
            responseList.add(dto);
        }
        return responseList;
    }

    // UPDATE
    public DrugInteractionResponseDto updateInteraction(Long id, DrugInteractionRequestDto request) {
        if (id == null) throw new BadRequestException("id is required");
        if (request == null) throw new BadRequestException("Request body is required");
        if (request.getDrug_id() != null && request.getInteractingdrug_id() != null
                && request.getDrug_id().equals(request.getInteractingdrug_id())) {
            throw new BadRequestException("drug_id and interactingdrug_id cannot be the same");
        }

        DrugInteraction existing = drugInteractionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("DrugInteraction not found: " + id));

        Drug mainDrug = drugrepo.findById(request.getDrug_id())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + request.getDrug_id()));
        Drug interactingDrug = drugrepo.findById(request.getInteractingdrug_id())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + request.getInteractingdrug_id()));

        existing.setDrug(mainDrug);
        existing.setInteractingdrug(interactingDrug);
        existing.setSeverity(request.getSeverity());
        existing.setDescription(request.getDescription());

        DrugInteraction save = drugInteractionRepo.save(existing);

        DrugInteractionResponseDto response = new DrugInteractionResponseDto();
        response.setInteractionID(save.getInteractionID());
        response.setDrug_id(save.getDrug().getDrugId());
        response.setInteractingdrug_id(save.getInteractingdrug().getDrugId());
        response.setSeverity(save.getSeverity());
        response.setDescription(save.getDescription());

        return response;
    }

    public String deleteDrugInteractionById(Long id) {
        if (id == null) throw new BadRequestException("id is required");
        // Optionally check existence to return 404 if missing
        if (!drugInteractionRepo.existsById(id)) {
            throw new NotFoundException("DrugInteraction not found: " + id);
        }
        drugInteractionRepo.deleteById(id);
        return "The interaction is deleted";
    }

    public String deleteAll() {
        drugInteractionRepo.deleteAll();
        return "All the interactions are deleted";
    }

    public Long findcountofrecords() {
        return drugInteractionRepo.findcountofrecords();
    }

    public Long getInteractingDrug(Long id) {
        if (id == null) throw new BadRequestException("drugid is required");
        return drugInteractionRepo.getInteractingDrug(id);
    }

    public List<String> getalternates(Long id) {
        if (id == null) throw new BadRequestException("drugid is required");
        return drugrepo.getDrugAlternatesByDrugId(id);
    }
}