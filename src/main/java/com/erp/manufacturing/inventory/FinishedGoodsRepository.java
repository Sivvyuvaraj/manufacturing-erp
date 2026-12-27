package com.erp.manufacturing.inventory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FinishedGoodsRepository extends JpaRepository<FinishedGoods, Long> {
	
	 Optional<FinishedGoods> findByProductId(Long productId);

}
