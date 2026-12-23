package com.erp.manufacturing.inventory;

import java.time.LocalDateTime;

public record TransactionResponse(
		 Long id,
	        String materialName,
	        Double quantity,
	        String unit,
	        StockTransactionType type,
	        String orderNumber,
	        String remarks,
	        LocalDateTime createdAt) {

    public static TransactionResponse from(StockTransaction t) {
        String orderNumber = null;
        if (t.getStageLog() != null) {
            orderNumber = t.getStageLog().getOrder().getOrderNumber();
        }

        return new TransactionResponse(
                t.getId(),
                t.getRawMaterial().getName(),
                t.getQuantity(),
                t.getRawMaterial().getUnit().name(),
                t.getType(),
                orderNumber,
                t.getRemarks(),
                t.getCreatedAt());
    }

}
