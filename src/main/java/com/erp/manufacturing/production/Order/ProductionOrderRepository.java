package com.erp.manufacturing.production.Order;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {

    boolean existsByOrderNumber(String orderNumber);

    List<ProductionOrder> findByDeliveryDateBetween(LocalDate from, LocalDate to);
}
