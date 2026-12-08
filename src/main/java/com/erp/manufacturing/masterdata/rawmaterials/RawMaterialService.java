package com.erp.manufacturing.masterdata.rawmaterials;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.DuplicateResourceException;
import com.erp.manufacturing.exception.ResourceNotFoundException;

@Service
public class RawMaterialService {
	private final RawMaterialRepository rawMaterialRepository;

	public RawMaterialService(RawMaterialRepository rawMaterialRepository) {

		this.rawMaterialRepository = rawMaterialRepository;
	}

	public RawMaterial createRawMaterial(RawMaterial rawMaterial) {
		if (rawMaterialRepository.existsByMaterialCode(rawMaterial.getMaterialCode())) {
			throw new DuplicateResourceException("this material code already exists :" + rawMaterial.getMaterialCode());
		}
		return rawMaterialRepository.save(rawMaterial);
	}

	public List<RawMaterial> getLowStockMaterials() {
		return rawMaterialRepository.findLowStockMaterials();
	}

	public List<RawMaterial> getAllRawMaterials() {
		return rawMaterialRepository.findAll();
	}

	public RawMaterial getRawMaterialById(Long id) {
		return rawMaterialRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Raw material not found with id: " + id));
	}

	public RawMaterial updateRawMaterial(Long id, RawMaterial updated) {
		RawMaterial existing = getRawMaterialById(id);
		existing.setName(updated.getName());
		existing.setUnit(updated.getUnit());
		existing.setStockQuantity(updated.getStockQuantity());
		existing.setReorderLevel(updated.getReorderLevel());
		return rawMaterialRepository.save(existing);
	}

	public void deleteRawMaterial(Long id) {
		RawMaterial existing = getRawMaterialById(id);
		rawMaterialRepository.delete(existing);
	}
}
