package com.example.pharmacy.controller;

import com.example.pharmacy.dto.response.DispenseRecordDTOLogResponse;
import com.example.pharmacy.dto.request.DispenseRecordDTORequest;
import com.example.pharmacy.dto.response.DispenseRecordDTOResponse;
import com.example.pharmacy.model.DispenseRecord;
import com.example.pharmacy.service.DispenseRecordService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@Data
@RestController
@RequestMapping("/PharmaDispense/DispenseRecord")
public class DispenseRecordController {

    @Autowired
    DispenseRecordService service;
    //1.-----------------------LOGS SHOWN IN ADMIN DASHBOARD-------------------------------------
    @GetMapping("/viewByDate/{date}")
    public ResponseEntity<List<DispenseRecordDTOLogResponse>> viewDispenseRecordByDate(@PathVariable LocalDate date){
        List<DispenseRecordDTOLogResponse> body = service.viewDispenseRecordByDate(date);
        return ResponseEntity.ok(body);
    }

    //2.--------------------TECHNICIAN CREATE NEW RECORD--------------------------

    @PostMapping("/create")
    public ResponseEntity<DispenseRecordDTOResponse> createDispenseRecord(
            @Valid @RequestBody DispenseRecordDTORequest record) {
        DispenseRecordDTOResponse body = service.createDispenseRecord(record);
        return ResponseEntity.ok(body);
    }


    //3.---------------DISPENSE RECORD LIST SHOWN IN TECHNICIAN DASHBOARD-------------------
    @GetMapping("/view")
    public ResponseEntity<List<DispenseRecord>> viewAllDispenseRecord(){
        List<DispenseRecord> body = service.viewAllDispenseRecord();
        return ResponseEntity.ok(body);
    }

    //--------------------WHEN TECHNICIAN CLICK ON THE PARTICULAR DISPENSE RECORD------------
    @GetMapping("/view/{id}")
    public ResponseEntity<DispenseRecordDTOResponse> viewDispenseRecord(@PathVariable int id){
        DispenseRecordDTOResponse body = service.viewDispenseRecord(id);
        return ResponseEntity.ok(body);
    }

    //---------------------ADMIN UPDATES THE DISPENSE RECORD--------------------------------
    @PutMapping("/update")
    public ResponseEntity<DispenseRecordDTOResponse> updateDispenseRecord(@RequestBody DispenseRecord record){
        DispenseRecordDTOResponse body = service.updateDispenseRecord(record);
        return  ResponseEntity.ok(body);
    }

    //---------------------ADMIN CLEAR A PARTICUALR DISPENSE RECORD--------------------------------
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> removeDispenseRecord(@PathVariable int id){
        service.removeDispenseRecord(id);
        return ResponseEntity.noContent().build();
    }

    //---------------------ADMIN CLEARS ALL THE DISPENSE RECORD--------------------------------
    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeAllDispenseRecord(){
        service.removeAllDispenseRecord();
        return ResponseEntity.noContent().build();
    }

}
