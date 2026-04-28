package com.example.pharmacy.service;

import com.example.pharmacy.dto.request.VendorRequestdto;
import com.example.pharmacy.dto.response.VendorResponsedto;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.mapper.VendorMapper;
import com.example.pharmacy.model.Vendor;
import com.example.pharmacy.model.VendorStatus;
import com.example.pharmacy.repo.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VendorService{
    @Autowired
    public VendorRepository vendorRepository;
    @Autowired
    public VendorMapper vendorMapper;

    public VendorResponsedto createVendor(VendorRequestdto vendorRequestDTO) {
        Vendor entity = vendorMapper.toEntity(vendorRequestDTO);
        Vendor saved = vendorRepository.save(entity);
        return vendorMapper.toResponse(saved);
    }


    public long countActiveVendors() {
        return vendorRepository.countActive(VendorStatus.ACTIVE);
    }


    public VendorResponsedto updateVendor(Long id, VendorRequestdto updatedVendor){
        Vendor existingVendor = vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + id));

        existingVendor.setName(updatedVendor.getName());
        existingVendor.setContactInfo(updatedVendor.getContactInfo());
        existingVendor.setRating(updatedVendor.getRating());
        existingVendor.setStatus(VendorStatus.INACTIVE);

        Vendor saved = vendorRepository.save(existingVendor);
        return vendorMapper.toResponse(saved);
    }

    public List<VendorResponsedto> getAllVendors() {
        return vendorRepository.findAll()
                .stream()
                .map(vendorMapper::toResponse)
                .collect(Collectors.toList());
    }

    public VendorResponsedto getVendorById(Long id){
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + id));
        return vendorMapper.toResponse(vendor);
    }

    public void deleteAllVendor(){
        vendorRepository.deleteAll();
    }

    public void deleteVendorById(Long id){
        if (!vendorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vendor not found with id: " + id);
        }
        vendorRepository.deleteById(id);
    }
}