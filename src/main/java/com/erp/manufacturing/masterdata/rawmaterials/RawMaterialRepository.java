package com.erp.manufacturing.masterdata.rawmaterials;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long> {

	boolean existsByMaterialCode(String materialCode);

	@Query("SELECT r FROM RawMaterial r WHERE r.stockQuantity < r.reorderLevel")
	List<RawMaterial> findLowStockMaterials();

}
