package com.example.pharmacy.mapper;

import com.example.pharmacy.dto.response.PurchaseOrderResponsedto;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.model.PurchaseOrderStatus;
import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.repo.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PurchaseOrderMapper {


    @Autowired
    VendorRepository vendorRepository;


    public PurchaseOrder toEntity(PurchaseOrder purchaseOrderRequestdto, Vendor vendor){
        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setOrderDate(purchaseOrderRequestdto.getOrderDate());
        purchaseOrder.setExpectedDate(purchaseOrderRequestdto.getExpectedDate());
        purchaseOrder.setStatus(PurchaseOrderStatus.CREATED);

        List<PurchaseOrder> listoforders=vendor.getPurchaseOrders();

        listoforders.add(purchaseOrder);

        vendor.setPurchaseOrders(listoforders);

        vendorRepository.save(vendor);

        purchaseOrder.setVendor(vendor);

        return purchaseOrder;
    }

    public PurchaseOrderResponsedto toResponse(PurchaseOrder purchaseOrder) {
        PurchaseOrderResponsedto dto = new PurchaseOrderResponsedto();

        dto.setPOID(purchaseOrder.getPOID());
        dto.setVendorID(purchaseOrder.getVendor().getVendorID());
        dto.setOrderDate(purchaseOrder.getOrderDate());
        dto.setExpectedDate(purchaseOrder.getExpectedDate());
        dto.setStatus(purchaseOrder.getStatus());
        dto.setItem(purchaseOrder.getItem());

        return dto;
    }

}