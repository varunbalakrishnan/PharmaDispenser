package com.example.pharmacy.repo;

import com.example.pharmacy.model.PrescriptionItem;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionItemRepository extends JpaRepository<PrescriptionItem, Long> {

    @Query("SELECT pi FROM PrescriptionItem pi WHERE pi.prescription.prescriptionId = :prescriptionId")
    List<PrescriptionItem> findAllByPrescriptionId(@Param("prescriptionId") Long prescriptionId);
}