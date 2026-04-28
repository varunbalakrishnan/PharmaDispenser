package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.InventoryItemRequestDto;
import com.example.pharmacy.dto.response.InventoryResponseDto;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.NotFoundException;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.InventoryItem;
import com.example.pharmacy.repo.DrugRepo;
import com.example.pharmacy.repo.InventoryItemRepo;
import com.example.pharmacy.repo.StockTransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryItemService {

    @Autowired
    private InventoryItemRepo inventoryItemRepo;

    @Autowired
    private DrugRepo drugRepo;

    @Autowired
    private StockTransactionRepo stockTransactionRepo;

    public InventoryResponseDto createInventoryItem(InventoryItemRequestDto requestDto) {
        if (requestDto == null) {
            throw new BadRequestException("Request body is required");
        }

        Drug drug = drugRepo.findById(requestDto.getDrugId())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + requestDto.getDrugId()));

        InventoryItem inventoryItem = new InventoryItem();
        inventoryItem.setDrugobj(drug);
        inventoryItem.setBatchNumber(requestDto.getBatchNumber());
        inventoryItem.setExpiryDate(requestDto.getExpiryDate());
        inventoryItem.setQuantityonHand(requestDto.getQuantityonHand());
        inventoryItem.setReorderLevel(requestDto.getReorderLevel());

        InventoryItem savedItem = inventoryItemRepo.save(inventoryItem);

        InventoryResponseDto response = new InventoryResponseDto();
        response.setInventoryID(savedItem.getInventoryID());
        response.setDrugId(savedItem.getDrugobj().getDrugId());
        response.setBatchNumber(savedItem.getBatchNumber());
        response.setExpiryDate(savedItem.getExpiryDate());
        response.setQuantityonHand(savedItem.getQuantityonHand());
        response.setReorderLevel(savedItem.getReorderLevel());

        return response;
    }

    public InventoryResponseDto getInventoryItemById(Long id) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }

        InventoryItem item = inventoryItemRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("InventoryItem not found: " + id));

        InventoryResponseDto response = new InventoryResponseDto();
        response.setInventoryID(item.getInventoryID());
        response.setDrugId(item.getDrugobj().getDrugId());
        response.setBatchNumber(item.getBatchNumber());
        response.setExpiryDate(item.getExpiryDate());
        response.setQuantityonHand(item.getQuantityonHand());
        response.setReorderLevel(item.getReorderLevel());

        return response;
    }

    public List<InventoryResponseDto> getAll() {
        List<InventoryItem> items = inventoryItemRepo.findAll();
        List<InventoryResponseDto> responseList = new ArrayList<>();

        for (InventoryItem item : items) {
            InventoryResponseDto response = new InventoryResponseDto();
            response.setInventoryID(item.getInventoryID());
            response.setDrugId(item.getDrugobj().getDrugId());
            response.setBatchNumber(item.getBatchNumber());
            response.setExpiryDate(item.getExpiryDate());
            response.setQuantityonHand(item.getQuantityonHand());
            response.setReorderLevel(item.getReorderLevel());
            responseList.add(response);
        }
        return responseList;
    }

    public InventoryResponseDto updateInventoryItem(Long id, InventoryItemRequestDto requestDto) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }
        if (requestDto == null) {
            throw new BadRequestException("Request body is required");
        }

        InventoryItem existing = inventoryItemRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("InventoryItem not found: " + id));

        Drug drug = drugRepo.findById(requestDto.getDrugId())
                .orElseThrow(() -> new NotFoundException("Drug not found: " + requestDto.getDrugId()));

        existing.setBatchNumber(requestDto.getBatchNumber());
        existing.setExpiryDate(requestDto.getExpiryDate());
        existing.setReorderLevel(requestDto.getReorderLevel());
        existing.setQuantityonHand(requestDto.getQuantityonHand());
        existing.setDrugobj(drug);

        InventoryItem updatedItem = inventoryItemRepo.save(existing);

        InventoryResponseDto response = new InventoryResponseDto();
        response.setInventoryID(updatedItem.getInventoryID());
        response.setDrugId(updatedItem.getDrugobj().getDrugId());
        response.setBatchNumber(updatedItem.getBatchNumber());
        response.setExpiryDate(updatedItem.getExpiryDate());
        response.setQuantityonHand(updatedItem.getQuantityonHand());
        response.setReorderLevel(updatedItem.getReorderLevel());

        return response;
    }

    public String deleteInventoryItemById(Long id) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }
        if (!inventoryItemRepo.existsById(id)) {
            throw new NotFoundException("InventoryItem not found: " + id);
        }
        inventoryItemRepo.deleteById(id);
        return "The Inventory Item has been successfully deleted";
    }

    public String deleteAll() {
        inventoryItemRepo.deleteAll();
        return "The InventoryItem table has been successfully cleared";
    }

    public List<InventoryResponseDto> reorderdrugs() {
        return inventoryItemRepo.findItemsNeedingReorder();
    }

    public Optional<Long> findquantitybasedonDrug(Long drugId) {
        if (drugId == null) {
            throw new BadRequestException("drugId is required");
        }
        if (!drugRepo.existsById(drugId)) {
            throw new NotFoundException("Drug not found: " + drugId);
        }
        return inventoryItemRepo.finddrugquantitybasedonId(drugId);
    }
}