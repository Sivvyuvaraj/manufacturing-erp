package com.erp.manufacturing.production.Order;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductionOrderRequest( 
	 @NotBlank String orderNumber,
     @NotNull Long productId,
     @NotNull @Positive Integer quantity,
     @NotNull LocalDate deliveryDate) {}

