package com.erp.manufacturing.bom;


import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.DuplicateResourceException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.masterdata.product.Product;
import com.erp.manufacturing.masterdata.product.ProductRepository;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterial;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterialRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BomService {
    private final BomItemRepository bomRepo;
    private final ProductRepository productRepo;
    private final RawMaterialRepository rawRepo;

    public BomItem add(BomRequest req) {
        Product p = productRepo.findById(req.productId())
            .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + req.productId()));
        RawMaterial rm = rawRepo.findById(req.rawMaterialId())
            .orElseThrow(() -> new ResourceNotFoundException("Raw material not found: " + req.rawMaterialId()));
        if (bomRepo.existsByProductIdAndRawMaterialId(p.getId(), rm.getId())) {
            throw new DuplicateResourceException("This raw material is already in the BOM of this product");
        }
        BomItem item = new BomItem();
        item.setProduct(p);
        item.setRawMaterial(rm);
        item.setQuantityPerTyre(req.quantityPerTyre());
        return bomRepo.save(item);
    }

    public List<BomItem> getByProduct(Long productId) {
        if (!productRepo.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found: " + productId);
        }
        return bomRepo.findByProductId(productId);
    }

    public BomItem updateQuantity(Long id, Double quantityPerTyre) {
        if (quantityPerTyre == null || quantityPerTyre <= 0) {
            throw new BadRequestException("quantityPerTyre must be greater than 0");
        }
        BomItem item = bomRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("BOM item not found: " + id));
        item.setQuantityPerTyre(quantityPerTyre);
        return bomRepo.save(item);
    }

    public void delete(Long id) {
        if (!bomRepo.existsById(id)) {
            throw new ResourceNotFoundException("BOM item not found: " + id);
        }
        bomRepo.deleteById(id);
    }

    
    public List<MaterialRequirement> calculateRequirement(Long productId, int quantity) {
    	
    	if (quantity <= 0) {
    	    throw new BadRequestException("quantity must be greater than 0");
    	}
    	
        List<BomItem> items = getByProduct(productId);
        if (items.isEmpty()) {
            throw new BadRequestException("No BOM defined for this product");
        }
        return items.stream().map(i -> {
            double required = i.getQuantityPerTyre() * quantity;
            double available = i.getRawMaterial().getStockQuantity().doubleValue();
            return new MaterialRequirement(
                i.getRawMaterial().getMaterialCode(), i.getRawMaterial().getName(),
                i.getRawMaterial().getUnit() == null ? null : i.getRawMaterial().getUnit().toString(),
                required, available, available >= required);
        }).toList();
    }
}