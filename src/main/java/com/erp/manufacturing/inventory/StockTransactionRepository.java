package com.erp.manufacturing.inventory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StockTransactionRepository extends JpaRepository<StockTransaction, Long> {
	
	 List<StockTransaction> findByRawMaterialIdOrderByCreatedAtDesc(Long rawMaterialId);

	    List<StockTransaction> findAllByOrderByCreatedAtDesc();

}
