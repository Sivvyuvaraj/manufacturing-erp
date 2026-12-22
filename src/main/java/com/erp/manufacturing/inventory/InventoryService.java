package com.erp.manufacturing.inventory;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.manufacturing.bom.BomItem;
import com.erp.manufacturing.bom.BomItemRepository;
import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterial;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterialRepository;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Stage.StageLog;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final RawMaterialRepository rawRepo;
    private final StockTransactionRepository txRepo;
    private final BomItemRepository bomRepo;

    @Transactional
    public StockTransaction stockIn(StockRequest req) {
        RawMaterial rm = rawRepo.findById(req.rawMaterialId())
                .orElseThrow(() -> new ResourceNotFoundException("Raw material not found: " + req.rawMaterialId()));

        rm.setStockQuantity(rm.getStockQuantity() + req.quantity());
        rawRepo.save(rm);

        StockTransaction tx = new StockTransaction();
        tx.setRawMaterial(rm);
        tx.setType(StockTransactionType.IN);
        tx.setQuantity(req.quantity());
        tx.setRemarks(req.remarks());
        return txRepo.save(tx);
    }

    @Transactional
    public void consumeForMixing(StageLog log, ProductionOrder order, int pieces) {
        List<BomItem> items = bomRepo.findByProductId(order.getProduct().getId());
        if (items.isEmpty()) {
            throw new BadRequestException("No BOM defined for product: " + order.getProduct().getName());
        }

        
        for (BomItem item : items) {
            double required = item.getQuantityPerTyre() * pieces;
            RawMaterial rm = item.getRawMaterial();
            if (rm.getStockQuantity() < required) {
                throw new BadRequestException("Insufficient stock for " + rm.getName()
                        + ": required " + required + ", available " + rm.getStockQuantity());
            }
        }

        
        for (BomItem item : items) {
            double required = item.getQuantityPerTyre() * pieces;
            RawMaterial rm = item.getRawMaterial();
            rm.setStockQuantity(rm.getStockQuantity() - required);
            rawRepo.save(rm);

            StockTransaction tx = new StockTransaction();
            tx.setRawMaterial(rm);
            tx.setType(StockTransactionType.OUT);
            tx.setQuantity(required);
            tx.setStageLog(log);
            tx.setRemarks("Mixing - order " + order.getOrderNumber());
            txRepo.save(tx);
        }
    }

    public List<StockTransaction> getTransactions(Long materialId) {
        if (materialId == null) {
            return txRepo.findAllByOrderByCreatedAtDesc();
        }
        if (!rawRepo.existsById(materialId)) {
            throw new ResourceNotFoundException("Raw material not found: " + materialId);
        }
        return txRepo.findByRawMaterialIdOrderByCreatedAtDesc(materialId);
    }
}
