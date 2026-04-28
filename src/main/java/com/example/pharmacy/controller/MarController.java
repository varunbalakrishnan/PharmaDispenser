package com.example.pharmacy.controller;

import com.example.pharmacy.dto.request.MarDTORequest;
import com.example.pharmacy.dto.response.MarDTOResponse;
import com.example.pharmacy.model.MAR;
import com.example.pharmacy.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/PharmaDispense/Mar")
public class MarController {

    @Autowired
    MarService service;

    //---------MAR RECORD CREATED AFTER PHYSICIAN CREATES PRESCRIPTION----------------------
    @PostMapping("/create")
    public ResponseEntity<MarDTOResponse> create(@Valid @RequestBody MarDTORequest obj){
        MarDTOResponse body = service.create(obj);
        return ResponseEntity.ok(body);
    }

    //---------MAR RECORD VIEWED BY ADMIN, PHARMACIST, PHYSICIAN----------------------------
    @GetMapping("/viewList")
    public ResponseEntity<List<MAR>> read(){
        List<MAR> body = service.read();
        return ResponseEntity.ok(body);
    }

    //---------ADMIN HAS THE ACCESS TO REMOVE THE MAR RECORD--------------------------------
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteMAR(@PathVariable int id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
