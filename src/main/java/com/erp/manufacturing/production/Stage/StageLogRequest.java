package com.erp.manufacturing.production.Stage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record StageLogRequest( @NotNull Long orderId,
        @NotNull StageName stage,
        @NotNull Long machineId,
        @NotNull Shift shift,
        @NotBlank String operatorName,
        @Positive int inputQuantity,
        @PositiveOrZero int goodQuantity,
        @PositiveOrZero int repairQuantity,
        @PositiveOrZero int scrapQuantity) {

}
 