package com.example.pharmacy.controller;
import com.example.pharmacy.dto.request.VendorRequestdto;
import com.example.pharmacy.dto.response.VendorResponsedto;
import com.example.pharmacy.service.VendorService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pharmaDispense/vendor")
@Validated
public class VendorController {
    @Autowired
    public VendorService vendorService;

    @PostMapping("/create")
    public ResponseEntity<VendorResponsedto> createVendor(@RequestBody @Valid VendorRequestdto vendorRequestDTO){
        VendorResponsedto created = vendorService.createVendor(vendorRequestDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/modify/{id}")
    public ResponseEntity<VendorResponsedto> updateVendor(
            @PathVariable @Min(value = 1, message = "Id must be a positive number") Long id,
            @RequestBody @Valid VendorRequestdto vendorRequestDTO){
        VendorResponsedto updated = vendorService.updateVendor(id, vendorRequestDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveVendorsCount() {
        long count = vendorService.countActiveVendors();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/viewList")
    public ResponseEntity<List<VendorResponsedto>> getAllVendors(){
        List<VendorResponsedto> list = vendorService.getAllVendors();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<VendorResponsedto> getVendorById(
            @PathVariable @Min(value = 1, message = "Id must be a positive number") Long id){
        VendorResponsedto vendor = vendorService.getVendorById(id);
        return ResponseEntity.ok(vendor);
    }

    @DeleteMapping("/removeList")
    public ResponseEntity<Void> deleteAllVendor(){
        vendorService.deleteAllVendor();
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteVendorById(
            @PathVariable @Min(value = 1, message = "Id must be a positive number") Long id){
        vendorService.deleteVendorById(id);
        return ResponseEntity.noContent().build();
    }
}