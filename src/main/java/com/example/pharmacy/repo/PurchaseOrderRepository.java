package com.example.pharmacy.repo;

import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.model.PurchaseOrderStatus;
import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.model.VendorStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    @Query("SELECT p FROM PurchaseOrder p WHERE p.vendor.VendorID = :vendorId")
    List<PurchaseOrder> getOrdersByVendorId(@Param("vendorId") Long vendorId);

    @Query("select count(p) from PurchaseOrder p where p.Status = :status")
    long countActive(@Param("status") PurchaseOrderStatus status);

    @Modifying
    @Transactional
    @Query("DELETE FROM PurchaseOrder p WHERE p.vendor.VendorID = :vendorId")
    void deleteOrdersByVendorId(@Param("vendorId") Long vendorId);

}
