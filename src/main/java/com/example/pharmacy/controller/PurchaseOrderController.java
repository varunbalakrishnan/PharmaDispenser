package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.PurchaseOrderRequestdto;
import com.example.pharmacy.dto.response.PurchaseOrderResponsedto;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.service.PurchaseOrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/pharmaDispense/purchase-orders")
public class PurchaseOrderController {

    @Autowired
    PurchaseOrderService purchaseOrderService;

    @PostMapping("/create")
    public ResponseEntity<PurchaseOrderResponsedto> createOrder(@RequestBody PurchaseOrder purchaseOrder){
        PurchaseOrderResponsedto response = purchaseOrderService.createOrder(purchaseOrder);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/count/current")
    public ResponseEntity<Long> getCurrentPurchaseOrdersCount() {
        long count = purchaseOrderService.countCurrentPurchaseOrders();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/viewList")
    public ResponseEntity<List<PurchaseOrderResponsedto>> getAllOrders(){
        List<PurchaseOrderResponsedto> list = purchaseOrderService.getAllOrders();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<PurchaseOrderResponsedto> getOrdersById(@PathVariable @Positive Long id){
        PurchaseOrderResponsedto order = purchaseOrderService.getOrdersById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/view-vendor/{VendorID}")
    public ResponseEntity<List<PurchaseOrderResponsedto>> getOrdersByVendorId(@PathVariable("VendorID") @Positive Long VendorID){
        List<PurchaseOrderResponsedto> list = purchaseOrderService.getOrdersByVendorId(VendorID);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/modify/{id}")
    public ResponseEntity<PurchaseOrderResponsedto> updatePurchaseOrderById(
            @PathVariable @Positive Long id,
            @RequestBody PurchaseOrder purchaseOrder){
        PurchaseOrderResponsedto updated = purchaseOrderService.updatePurchaseOrderById(id, purchaseOrder);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/removeList")
    public ResponseEntity<Void> deleteOrders(){
        purchaseOrderService.deleteOrders();
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteOrdersById(@PathVariable @Positive Long id){
        purchaseOrderService.deleteOrdersById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/remove-vendor/{VendorID}")
    public ResponseEntity<Void> deleteOrdersByVendorId(@PathVariable("VendorID") @Positive Long vendorId) {
        purchaseOrderService.deleteOrdersByVendorId(vendorId);
        return ResponseEntity.noContent().build();
    }
}