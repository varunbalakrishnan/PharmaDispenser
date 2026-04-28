package com.example.pharmacy.mapper;

import com.example.pharmacy.dto.response.POItemResponsedto;
import com.example.pharmacy.model.Drug;
import com.example.pharmacy.model.POItem;
import com.example.pharmacy.model.PurchaseOrder;
import com.example.pharmacy.service.POItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class POItemMapper {


    public POItem toEntity(POItem poItemRequestdto, PurchaseOrder purchaseOrder, Drug Drugobj){

        POItem poItem = new POItem();
        poItem.setReceivedQty(poItemRequestdto.getReceivedQty());
        poItem.setOrderedQty(poItemRequestdto.getOrderedQty());
        poItem.setPurchaseOrder(purchaseOrder);
        poItem.setDrugObj(Drugobj);
        return poItem;
    }

    public POItemResponsedto toResponse(POItem poItem){

        POItemResponsedto poItemResponsedto = new POItemResponsedto();
        poItemResponsedto.setPOItemID(poItem.getPOItemID());
        poItemResponsedto.setPOID(poItem.getPurchaseOrder().getPOID());
        poItemResponsedto.setDrugID(poItem.getDrugObj().getDrugId());
        poItemResponsedto.setOrderedQty(poItem.getOrderedQty());
        poItemResponsedto.setReceivedQty(poItem.getReceivedQty());

        return poItemResponsedto;
    }
}
