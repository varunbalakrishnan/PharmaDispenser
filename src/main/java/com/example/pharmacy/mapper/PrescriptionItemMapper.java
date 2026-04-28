package com.example.pharmacy.mapper;

import com.example.pharmacy.dto.response.PrescriptionItemResponsedto;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.Prescription;
import com.example.pharmacy.model.PrescriptionItem;
import org.springframework.stereotype.Component;

@Component
public class PrescriptionItemMapper {

    public PrescriptionItem toEntity(PrescriptionItem prescriptionItemRequestdto, Drug DrugObj, Prescription prescription){

        PrescriptionItem prescriptionItem = new PrescriptionItem();
        prescriptionItem.setDose(prescriptionItemRequestdto.getDose());
        prescriptionItem.setFrequency(prescriptionItemRequestdto.getFrequency());
        prescriptionItem.setQuantity(prescriptionItemRequestdto.getQuantity());
        prescriptionItem.setDurationDays(prescriptionItemRequestdto.getDurationDays());

        return prescriptionItem;
    }

    public PrescriptionItemResponsedto toResponse(PrescriptionItem prescriptionItem){

        PrescriptionItemResponsedto prescriptionItemResponsedto = new PrescriptionItemResponsedto();
        prescriptionItemResponsedto.setPrescriptionItemID(prescriptionItem.getPrescriptionItemID());
        prescriptionItemResponsedto.setPrescriptionId(prescriptionItem.getPrescription().getPrescriptionId());
        prescriptionItemResponsedto.setDrugId(prescriptionItem.getDrugObj().getDrugId());
        prescriptionItemResponsedto.setDose(prescriptionItem.getDose());
        prescriptionItemResponsedto.setFrequency(prescriptionItem.getFrequency());
        prescriptionItemResponsedto.setQuantity(prescriptionItem.getQuantity());
        prescriptionItemResponsedto.setDurationDays(prescriptionItem.getDurationDays());

        return prescriptionItemResponsedto;
    }
}
