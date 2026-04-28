package com.example.pharmacy.repo;

import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepo extends JpaRepository<Prescription,Long> {
    //write the query for getting all the prescription.
    List<Prescription> findByPhysicianUserID(Integer userID);
}
