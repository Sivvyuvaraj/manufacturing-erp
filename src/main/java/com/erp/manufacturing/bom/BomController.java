package com.erp.manufacturing.bom;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bom")
@RequiredArgsConstructor
public class BomController {
	private final BomService service;

	@PostMapping
	public ResponseEntity<BomItem> add(@Valid @RequestBody BomRequest req) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.add(req));
	}

	@GetMapping("/product/{productId}")
	public List<BomItem> getByProduct(@PathVariable Long productId) {
		return service.getByProduct(productId);
	}

	@GetMapping("/product/{productId}/requirement")
	public List<MaterialRequirement> requirement(@PathVariable Long productId, @RequestParam int quantity) {
		return service.calculateRequirement(productId, quantity);
	}

	@PutMapping("/{id}")
	public BomItem update(@PathVariable Long id, @RequestParam Double quantityPerTyre) {
		return service.updateQuantity(id, quantityPerTyre);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
