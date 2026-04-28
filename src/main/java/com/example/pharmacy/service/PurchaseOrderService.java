package com.example.pharmacy.service;

import com.example.pharmacy.dto.response.PurchaseOrderResponsedto;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.mapper.PurchaseOrderMapper;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.model.PurchaseOrderStatus;
import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.model.VendorStatus;
import com.example.pharmacy.repo.PurchaseOrderRepository;
import com.example.pharmacy.repo.VendorRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;

@Service
@Validated // enables method parameter validation
public class PurchaseOrderService {
    @Autowired
    PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    VendorRepository vendorRepository;

    @Autowired
    PurchaseOrderMapper purchaseOrderMapper;

    public PurchaseOrderResponsedto createOrder(@NotNull(message = "Order cannot be null")
                                                @Valid PurchaseOrder order) {
        // Validate incoming order and vendor
        if (order.getVendor() == null || order.getVendor().getVendorID() == null) {
            throw new IllegalArgumentException("Vendor and vendorID are required for creating a purchase order");
        }

        // Ensure vendor exists
        Vendor vendor = vendorRepository.findById(order.getVendor().getVendorID())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vendor not found with id: " + order.getVendor().getVendorID()
                ));

        Objects.requireNonNull(order.getOrderDate(), "orderDate cannot be null");
        Objects.requireNonNull(order.getExpectedDate(), "expectedDate cannot be null");

        PurchaseOrder entity = purchaseOrderMapper.toEntity(order, vendor);
        PurchaseOrder saved = purchaseOrderRepository.save(entity);
        return purchaseOrderMapper.toResponse(saved);
    }

    public PurchaseOrderResponsedto updatePurchaseOrderById(
            @NotNull @Min(value = 1, message = "Id must be a positive number") Long id,
            @NotNull(message = "updatedPurchaseOrder cannot be null") @Valid PurchaseOrder updatedPurchaseOrder) {

        // Validate body essentials (no logic changes)
        Objects.requireNonNull(updatedPurchaseOrder.getOrderDate(), "orderDate cannot be null");
        Objects.requireNonNull(updatedPurchaseOrder.getExpectedDate(), "expectedDate cannot be null");

        PurchaseOrder existingPurchaseOrder = purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order not found with id: " + id));

        // Keep your current assignments (no logic change)
        existingPurchaseOrder.setOrderDate(updatedPurchaseOrder.getOrderDate());
        existingPurchaseOrder.setExpectedDate(updatedPurchaseOrder.getExpectedDate());


        boolean allItemsCompleted = existingPurchaseOrder.getItem()
                .stream().allMatch(item -> item.getReceivedQty() >= item.getOrderedQty());

        if (allItemsCompleted) {
            existingPurchaseOrder.setStatus(PurchaseOrderStatus.CLOSED);
        } else {
            existingPurchaseOrder.setStatus(PurchaseOrderStatus.CREATED);
        }


        PurchaseOrder s = purchaseOrderRepository.save(existingPurchaseOrder);

        return (PurchaseOrderResponsedto) purchaseOrderRepository.findById(id).stream().map(purchaseOrderMapper::toResponse);
    }

    public List<PurchaseOrderResponsedto> getAllOrders() {

        return purchaseOrderRepository.findAll().stream().map(purchaseOrderMapper::toResponse).toList();
    }

    public long countCurrentPurchaseOrders() {

        return purchaseOrderRepository.countActive(PurchaseOrderStatus.CREATED);
    }

    @Transactional
    public PurchaseOrderResponsedto getOrdersById(
            @NotNull @Min(value = 1, message = "Id must be a positive number") Long id) {

        return purchaseOrderRepository.findById(id)
                .map(purchaseOrderMapper::toResponse)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Purchase order not found with id: " + id));
    }

    public List<PurchaseOrderResponsedto> getOrdersByVendorId(
            @NotNull @Min(value = 1, message = "Vendor id must be a positive number") Long vendorId) {

        vendorRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + vendorId));

        return purchaseOrderRepository.getOrdersByVendorId(vendorId)
                .stream()
                .map(purchaseOrderMapper::toResponse)
                .toList();
    }

    public void deleteOrders() {

        purchaseOrderRepository.deleteAll();
    }

    public void deleteOrdersByVendorId(
            @NotNull @Min(value = 1, message = "Vendor id must be a positive number") Long vendorId) {

        vendorRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + vendorId));

        purchaseOrderRepository.deleteOrdersByVendorId(vendorId);
    }

    public void deleteOrdersById(@NotNull @Min(value = 1, message = "Id must be a positive number") Long id) {
        PurchaseOrder order = purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order not found with id: " + id));

        order.setVendor(null);
        purchaseOrderRepository.save(order);
        purchaseOrderRepository.deleteById(id);
    }
}