package com.erp.manufacturing.masterdata.product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

	boolean existsByProductCode(String productCode);
}
