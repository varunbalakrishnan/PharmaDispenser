package com.example.pharmacy.service;

import com.example.pharmacy.dto.response.POItemResponsedto;
import com.example.pharmacy.exception.BadRequestException;
import com.example.pharmacy.exception.DrugNotFoundException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.mapper.POItemMapper;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.POItem;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.repo.DrugRepository;
import com.example.pharmacy.repo.POItemRepository;
import com.example.pharmacy.repo.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class POItemService {

    @Autowired
    private POItemRepository poItemRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private DrugRepository drugRepository;

    @Autowired
    private POItemMapper poItemMapper;

    public POItemResponsedto createPOItem(POItem requestDto) {
        if (requestDto == null) {
            throw new BadRequestException("poItem is null");
        }
        if (requestDto.getPurchaseOrder() == null) {
            throw new BadRequestException("purchaseOrder is missing in JSON");
        }

        Long poId = requestDto.getPurchaseOrder().getPOID();
        if (poId == null || poId <= 0) {
            throw new BadRequestException("purchaseOrder.POID is missing or invalid in JSON");
        }

        PurchaseOrder purchaseOrder = purchaseOrderRepository
                .findById(poId)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase Order not found: " + poId));

        if (requestDto.getDrugObj() == null) {
            throw new DrugNotFoundException("drugObj is missing in JSON");
        }
        Long drugId = requestDto.getDrugObj().getDrugId();
        if (drugId == null || drugId <= 0) {
            throw new DrugNotFoundException("drugObj.drugId is missing or invalid in JSON");
        }

        Drug drug = drugRepository.findById(drugId)
                .orElseThrow(() -> new DrugNotFoundException("Drug not found: " + drugId));

        POItem poItem = poItemMapper.toEntity(requestDto, purchaseOrder, drug);

        // Ensure links are explicitly set (preserve your logic)
        poItem.setPurchaseOrder(purchaseOrder);
        poItem.setDrugObj(drug);

        List<POItem> list = (purchaseOrder.getItem() != null)
                ? purchaseOrder.getItem()
                : new ArrayList<>();
        list.add(poItem);
        purchaseOrder.setItem(list);

        POItem saved = poItemRepository.save(poItem);
        return poItemMapper.toResponse(saved);
    }

    public POItemResponsedto updatePOItem(Long id, POItem updatedDto) {
        POItem existingPOItem = getPOItemEntityByID(id);

        existingPOItem.setOrderedQty(updatedDto.getOrderedQty());
        existingPOItem.setReceivedQty(updatedDto.getReceivedQty());

        POItem saved = poItemRepository.save(existingPOItem);
        return poItemMapper.toResponse(saved);
    }

    public List<POItemResponsedto> getAllPOItems() {
        return poItemRepository.findAll()
                .stream()
                .map(poItemMapper::toResponse)
                .collect(Collectors.toList());
    }

    public POItemResponsedto getPOItemByID(Long id) {
        POItem poItem = getPOItemEntityByID(id);
        return poItemMapper.toResponse(poItem);
    }

    private POItem getPOItemEntityByID(Long id) {
        return poItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id + " ID not found"));
    }

    public List<POItemResponsedto> getPOItemsByPOID(Long poid) {
        if (poid == null || poid <= 0) {
            throw new BadRequestException("purchaseOrder.POID is missing or invalid in JSON");
        }

        purchaseOrderRepository.findById(poid)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase Order not found"));

        List<POItem> items = poItemRepository.findByPurchaseOrder_POID(poid);
        return items.stream()
                .map(poItemMapper::toResponse)
                .collect(Collectors.toList());
    }
}