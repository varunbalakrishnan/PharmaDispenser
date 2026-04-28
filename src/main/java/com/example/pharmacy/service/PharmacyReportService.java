package com.example.pharmacy.service;
import com.example.pharmacy.dto.request.PharmacyReportDTORequest;
import com.example.pharmacy.dto.response.PharmacyReportDTOResponse;
import com.example.pharmacy.exception.BadRequestException;

import com.example.pharmacy.exception.DatabaseOperationException;
import com.example.pharmacy.exception.ResourceNotFoundException;
import com.example.pharmacy.model.PharmacyReport;
import com.example.pharmacy.repo.PharmacyReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PharmacyReportService {
    @Autowired
    PharmacyReportRepository reportRepo;
    public PharmacyReportDTOResponse create(PharmacyReportDTORequest request) {
        try {
            PharmacyReport report = new PharmacyReport();
            report.setReportId(request.getReportId());
            report.setMetrics(request.getMetrics());
            report.setScope(request.getScope());
            report.setGeneratedDate(request.getGeneratedDate());
            PharmacyReport saved = reportRepo.save(report);
            PharmacyReportDTOResponse response = new PharmacyReportDTOResponse();
            response.setReportId(saved.getReportId());
            response.setScope(saved.getScope());
            response.setMetrics(saved.getMetrics());
            response.setGeneratedDate(saved.getGeneratedDate());
            return response;
        } catch (Exception ex) {
            throw new BadRequestException("Failed to create pharmacy report");
        }
    }
    public PharmacyReportDTOResponse readById(int id) {
        try {
            PharmacyReport saved = reportRepo.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Pharmacy Report not found with id: " + id));
            PharmacyReportDTOResponse response = new PharmacyReportDTOResponse();
            response.setReportId(saved.getReportId());
            response.setScope(saved.getScope());
            response.setMetrics(saved.getMetrics());
            response.setGeneratedDate(saved.getGeneratedDate());
            return response;
        } catch (Exception e) {
            throw new ResourceNotFoundException("Failed to fetch pharmacy report");
        }
    }
    public List<PharmacyReport> getAllReports() {
        try {
            return reportRepo.findAll();
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch pharmacy reports");
        }
    }
    public PharmacyReport update(int id, PharmacyReport obj) {
        try {
            PharmacyReport existing = reportRepo.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Pharmacy Report not found with id: " + id));
            obj.setReportId(existing.getReportId());
            return reportRepo.save(obj);
        } catch (Exception e) {
            throw new ResourceNotFoundException("Failed to Update Pharmacy Reports");
        }
    }
    public void deleteById(int id) {
        try {
            reportRepo.deleteById(id);
        } catch (Exception e) {
            throw new ResourceNotFoundException("Pharmacy Report not found with id: " + id);
        }
    }
}