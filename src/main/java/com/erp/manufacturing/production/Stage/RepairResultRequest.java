package com.erp.manufacturing.production.Stage;

import jakarta.validation.constraints.PositiveOrZero;

public record RepairResultRequest( @PositiveOrZero int repairedGood,
        @PositiveOrZero int repairedScrap) {

}
