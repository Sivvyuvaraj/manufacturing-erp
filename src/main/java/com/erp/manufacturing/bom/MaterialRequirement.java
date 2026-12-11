package com.erp.manufacturing.bom;


public record MaterialRequirement(
        String materialCode, String materialName, String unit,
        double required, double available, boolean sufficient) {}