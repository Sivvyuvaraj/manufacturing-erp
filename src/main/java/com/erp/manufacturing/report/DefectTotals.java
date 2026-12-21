package com.erp.manufacturing.report;

import com.erp.manufacturing.quality.DefectType;

public record DefectTotals(DefectType defectType, int quantity) {

}
