package com.example.pharmacy.repo;

import com.example.pharmacy.model.PharmacyReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacyReportRepository extends JpaRepository<PharmacyReport,Integer> {
}
