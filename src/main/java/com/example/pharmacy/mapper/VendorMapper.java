package com.example.pharmacy.mapper;

import com.example.pharmacy.dto.request.VendorRequestdto;
import com.example.pharmacy.dto.response.VendorResponsedto;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.model.VendorStatus;
import com.example.pharmacy.repo.PurchaseOrderRepository;
import com.example.pharmacy.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VendorMapper {

    @Autowired
    PurchaseOrderService purchaseOrderService;

    public Vendor toEntity(VendorRequestdto vendorRequestDTO){
        Vendor vendor = new Vendor();
        vendor.setName(vendorRequestDTO.getName());
        vendor.setContactInfo(vendorRequestDTO.getContactInfo());
        vendor.setRating(vendorRequestDTO.getRating());
        vendor.setStatus(VendorStatus.ACTIVE);

        return vendor;
    }

    public VendorResponsedto toResponse(Vendor vendor){

        VendorResponsedto vendorResponseDTO = new VendorResponsedto();
        vendorResponseDTO.setVendorID(vendor.getVendorID());
        vendorResponseDTO.setName(vendor.getName());
        vendorResponseDTO.setContactInfo(vendor.getContactInfo());
        vendorResponseDTO.setRating(vendor.getRating());
        vendorResponseDTO.setStatus(vendor.getStatus());
        vendorResponseDTO.setPurchaseOrders(vendor.getPurchaseOrders());

        return vendorResponseDTO;
    }
}
