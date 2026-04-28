package com.example.pharmacy.repo;

import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.model.VendorStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {


    @Query("select count(v) from Vendor v where v.Status = :status")
    long countActive(@Param("status") VendorStatus status);

}