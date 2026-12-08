package com.erp.manufacturing.bom;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BomRequest(
        @NotNull Long productId,
        @NotNull Long rawMaterialId,
        @NotNull @Positive Double quantityPerTyre) {}