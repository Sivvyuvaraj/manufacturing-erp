package com.erp.manufacturing.inventory;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockRequest( @NotNull Long rawMaterialId,
        @NotNull @Positive Double quantity,
        String remarks) {

}
