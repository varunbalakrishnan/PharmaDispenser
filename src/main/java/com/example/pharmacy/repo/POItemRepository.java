package com.example.pharmacy.repo;

import com.example.pharmacy.model.POItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface POItemRepository extends JpaRepository<POItem, Long> {

    List<POItem> findByPurchaseOrder_POID(Long poid);
}
