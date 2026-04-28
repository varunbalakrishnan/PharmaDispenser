package com.example.pharmacy.repo;

import com.example.pharmacy.model.DispenseRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.LocalDate;
import java.util.*;

@Repository
public interface DispenseRepository extends JpaRepository<DispenseRecord,Integer> {
    List<DispenseRecord> findByDispensedDate(LocalDate dispensedDate);
}
