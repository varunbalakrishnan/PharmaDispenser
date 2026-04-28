package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.StockTransactionRequestDto;
import com.example.pharmacy.dto.response.StockTransactionResponseDto;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.NotFoundException;
import com.example.pharmacy.model.InventoryItem;
import com.example.pharmacy.model.StockTransaction;
import com.example.pharmacy.repo.InventoryItemRepo;
import com.example.pharmacy.repo.StockTransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockTransactionService {

    @Autowired
    private StockTransactionRepo stockTransactionRepo;

    @Autowired
    private InventoryItemRepo inventoryItemRepo;

    public StockTransactionResponseDto create(Long inventoryId, StockTransactionRequestDto requestDto) {
        if (inventoryId == null) {
            throw new BadRequestException("inventoryId is required");
        }
        if (requestDto == null) {
            throw new BadRequestException("Request body is required");
        }

        InventoryItem inventoryItem = inventoryItemRepo.findById(inventoryId)
                .orElseThrow(() -> new NotFoundException("InventoryItem not found: " + inventoryId));

        StockTransaction stockTransaction = new StockTransaction();
        stockTransaction.setTransactionType(requestDto.getTransactionType());
        stockTransaction.setQuantity(requestDto.getQuantity());
        stockTransaction.setTransactionDate(requestDto.getTransactionDate());
        stockTransaction.setReferenceID(requestDto.getReferenceID());

        if(stockTransaction.getTransactionType().equalsIgnoreCase("Restock"))
        {

            InventoryItem item =inventoryItemRepo.findById(inventoryId).get();

            Long CurrentQuantity=item.getQuantityonHand();

            CurrentQuantity+=(stockTransaction.getQuantity());

            item.setQuantityonHand(CurrentQuantity);

            inventoryItemRepo.save(item);

        }

        // Manual link to the parent (kept as-is)
        stockTransaction.setInventoryItem(inventoryItem);

        StockTransaction saved = stockTransactionRepo.save(stockTransaction);

        StockTransactionResponseDto response = new StockTransactionResponseDto();
        response.setTransactionID(saved.getTransactionID());
        response.setTransactionType(saved.getTransactionType());
        response.setQuantity(saved.getQuantity());
        response.setTransactionDate(saved.getTransactionDate());
        response.setReferenceID(saved.getReferenceID());

        return response;
    }

    public StockTransactionResponseDto update(Long id, StockTransactionRequestDto requestDto) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }
        if (requestDto == null) {
            throw new BadRequestException("Request body is required");
        }

        StockTransaction existing = stockTransactionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("StockTransaction not found: " + id));

        existing.setQuantity(requestDto.getQuantity());
        existing.setTransactionDate(requestDto.getTransactionDate());
        existing.setTransactionType(requestDto.getTransactionType());
        existing.setReferenceID(requestDto.getReferenceID());

        StockTransaction updated = stockTransactionRepo.save(existing);

        StockTransactionResponseDto response = new StockTransactionResponseDto();
        response.setTransactionID(updated.getTransactionID());
        response.setTransactionType(updated.getTransactionType());
        response.setQuantity(updated.getQuantity());
        response.setTransactionDate(updated.getTransactionDate());
        response.setReferenceID(updated.getReferenceID());

        return response;
    }

    public StockTransactionResponseDto getbyId(Long id) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }

        StockTransaction stock = stockTransactionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("StockTransaction not found: " + id));

        StockTransactionResponseDto response = new StockTransactionResponseDto();
        response.setTransactionID(stock.getTransactionID());
        response.setTransactionType(stock.getTransactionType());
        response.setQuantity(stock.getQuantity());
        response.setTransactionDate(stock.getTransactionDate());
        response.setReferenceID(stock.getReferenceID());

        return response;
    }

    public List<StockTransactionResponseDto> getAll() {
        List<StockTransaction> transactions = stockTransactionRepo.findAll();
        List<StockTransactionResponseDto> dtoList = new ArrayList<>();

        for (StockTransaction stock : transactions) {
            StockTransactionResponseDto dto = new StockTransactionResponseDto();
            dto.setTransactionID(stock.getTransactionID());
            dto.setTransactionType(stock.getTransactionType());
            dto.setQuantity(stock.getQuantity());
            dto.setTransactionDate(stock.getTransactionDate());
            dto.setReferenceID(stock.getReferenceID());
            dtoList.add(dto);
        }
        return dtoList;
    }

    public String deletebyId(Long id) {
        if (id == null) {
            throw new BadRequestException("id is required");
        }

        // 1. Find the transaction
        StockTransaction stock = stockTransactionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("StockTransaction not found: " + id));

        // 2. Find the parent InventoryItem
        InventoryItem item = stock.getInventoryItem();

        if (item != null && item.getStockt() != null) {
            // 3. Remove the transaction from the InventoryItem's list (kept as-is)
            item.getStockt().remove(stock);

            // 4. Update the Parent so the DB knows the link is gone
            inventoryItemRepo.save(item);
        }

        // 5. Now delete the transaction record
        stockTransactionRepo.delete(stock);

        return "Stocktransaction item deleted";
    }

    public String deleteAll() {
        // 1. Get all inventory items
        List<InventoryItem> allItems = inventoryItemRepo.findAll();

        // 2. Clear the lists manually for every parent
        for (InventoryItem item : allItems) {
            if (item.getStockt() != null) {
                item.getStockt().clear();
            }
            inventoryItemRepo.save(item);
        }

        // 3. Now the StockTransaction table is free to be cleared
        stockTransactionRepo.deleteAll();

        return "Stocktransaction list deleted";
    }
}