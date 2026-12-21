package com.erp.manufacturing.report;

import java.time.LocalDate;
import java.util.List;

import com.erp.manufacturing.production.Stage.Shift;

public record ShiftReport(
		LocalDate date,
        Shift shift,
        int totalInput,
        int totalGood,
        int totalRepair,
        int totalScrap,
        double scrapPercent,
        List<Totals> stages,
        List<Totals> machines,
        List<Totals> operators,
        List<DefectTotals> topDefects) {

}
