package com.erp.manufacturing.quality;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DefectRequest( @NotNull Long stageLogId,
        @NotNull DefectType defectType,
        @NotNull DefectCategory category,
        @Positive int quantity,
        String remarks) {

}
