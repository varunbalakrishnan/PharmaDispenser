package com.example.pharmacy.controller;

import com.example.pharmacy.dto.response.PrescriptionItemResponsedto;
import com.example.pharmacy.model.PrescriptionItem;
import com.example.pharmacy.service.PrescriptionItemService;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@Table(name = "PrescriptionItem")
@RequestMapping("/pharmaDispense/PrescriptionItem")
public class PrescriptionItemController {

    @Autowired
    PrescriptionItemService prescriptionItemService;

    @PostMapping("/create")
    public ResponseEntity<PrescriptionItemResponsedto> createPrescriptionItem(@RequestBody PrescriptionItem prescriptionItem){
        PrescriptionItemResponsedto created = prescriptionItemService.createPrescriptionItem(prescriptionItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PrescriptionItemResponsedto> upadtePrescriptionItem(
            @PathVariable @Positive Long id,
            @RequestBody PrescriptionItem prescriptionItem){
        PrescriptionItemResponsedto updated = prescriptionItemService.updatePrescriptionById(id, prescriptionItem);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/viewList")
    public ResponseEntity<List<PrescriptionItemResponsedto>> getAllPrescriptionItem(){
        List<PrescriptionItemResponsedto> list = prescriptionItemService.getAllPrescriptionItem();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<PrescriptionItemResponsedto> getPrescriptionById(@PathVariable @Positive Long id){
        PrescriptionItemResponsedto item = prescriptionItemService.getPrescriptionItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/PrescriptionNO/{prescriptionId}")
    public ResponseEntity<List<PrescriptionItemResponsedto>> getByPrescriptionId(@PathVariable @Positive Long prescriptionId) {
        List<PrescriptionItemResponsedto> items = prescriptionItemService.getPrescriptionItemsByPrescriptionId(prescriptionId);
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> deleteAllPrescriptionItem(){
        prescriptionItemService.deleteAllPrescriptionItem();
        return ResponseEntity.noContent().build();
    }
}