package com.erp.manufacturing.masterdata.rawmaterials;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/raw-materials")
public class RawMaterialController {

	private final RawMaterialService rawMaterialService;

	public RawMaterialController(RawMaterialService rawMaterialService) {
		this.rawMaterialService = rawMaterialService;
	}

	@PostMapping
	public ResponseEntity<RawMaterial> create(@Valid @RequestBody RawMaterial rawMaterial) {
		return ResponseEntity.status(HttpStatus.CREATED).body(rawMaterialService.createRawMaterial(rawMaterial));
	}

	@GetMapping
	public List<RawMaterial> getAll() {
		return rawMaterialService.getAllRawMaterials();
	}

	@GetMapping("/{id}")
	public RawMaterial getById(@PathVariable Long id) {
		return rawMaterialService.getRawMaterialById(id);
	}

	@GetMapping("/low-stock")
	public List<RawMaterial> getLowStock() {
		return rawMaterialService.getLowStockMaterials();
	}

	@PutMapping("/{id}")
	public RawMaterial update(@PathVariable Long id, @Valid @RequestBody RawMaterial rawMaterial) {
		return rawMaterialService.updateRawMaterial(id, rawMaterial);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		rawMaterialService.deleteRawMaterial(id);
		return ResponseEntity.noContent().build();
	}
}
