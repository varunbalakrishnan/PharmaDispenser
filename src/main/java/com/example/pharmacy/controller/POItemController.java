package com.example.pharmacy.controller;

import com.example.pharmacy.dto.response.POItemResponsedto;
import com.example.pharmacy.model.POItem;
import com.example.pharmacy.service.POItemService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/pharmaDispense/POItem")
public class POItemController {

    @Autowired
    public POItemService poItemService;

    @PostMapping("/create")
    public ResponseEntity<POItemResponsedto> createPOItem(@RequestBody POItem poItem){
        POItemResponsedto created = poItemService.createPOItem(poItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/modify/{id}")
    public ResponseEntity<POItemResponsedto> updatePOItem(@PathVariable @Positive Long id, @RequestBody POItem poItem){
        POItemResponsedto updated = poItemService.updatePOItem(id, poItem);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/viewList")
    public ResponseEntity<List<POItemResponsedto>> getAllPOItems(){
        List<POItemResponsedto> items = poItemService.getAllPOItems();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<POItemResponsedto> getPOItemByID(@PathVariable @Positive Long id){
        POItemResponsedto poItem = poItemService.getPOItemByID(id);
        return ResponseEntity.ok(poItem);
    }

    @GetMapping("/View-POID/{poid}")
    public ResponseEntity<List<POItemResponsedto>> getItemsByPOID(@PathVariable("poid") @Positive Long poid) {
        List<POItemResponsedto> items = poItemService.getPOItemsByPOID(poid);
        return ResponseEntity.ok(items);
    }
}