package com.erp.manufacturing.masterdata.rawmaterials;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long> {
	
	boolean existsByMaterialcode(String materialCode);

}
