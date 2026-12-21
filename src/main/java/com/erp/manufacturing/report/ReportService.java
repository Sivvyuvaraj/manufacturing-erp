package com.erp.manufacturing.report;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.production.Stage.Shift;
import com.erp.manufacturing.production.Stage.StageLog;
import com.erp.manufacturing.production.Stage.StageLogRepository;
import com.erp.manufacturing.quality.Defect;
import com.erp.manufacturing.quality.DefectRepository;
import com.erp.manufacturing.quality.DefectType;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ReportService {
	  private final StageLogRepository logRepo;
	    private final DefectRepository defectRepo;

	    public ShiftReport getShiftReport(LocalDate date, Shift shift) {
	        LocalDateTime from = date.atStartOfDay();
	        LocalDateTime to = date.plusDays(1).atStartOfDay();

	        List<StageLog> logs = logRepo.findByShiftAndLoggedAtBetween(shift, from, to);

	        int[] overall = new int[4];
	        Map<String, int[]> byStage = new LinkedHashMap<>();
	        Map<String, int[]> byMachine = new LinkedHashMap<>();
	        Map<String, int[]> byOperator = new LinkedHashMap<>();
	        Map<DefectType, Integer> defectMap = new HashMap<>();

	        for (StageLog log : logs) {
	            String machineCode = log.getMachine() == null ? "UNKNOWN" : log.getMachine().getMachineCode();
	            String operator = log.getOperatorName() == null ? "UNKNOWN" : log.getOperatorName();

	            add(overall, log);
	            add(byStage.computeIfAbsent(log.getStage().name(), k -> new int[4]), log);
	            add(byMachine.computeIfAbsent(machineCode, k -> new int[4]), log);
	            add(byOperator.computeIfAbsent(operator, k -> new int[4]), log);

	            for (Defect d : defectRepo.findByStageLogId(log.getId())) {
	                defectMap.merge(d.getDefectType(), d.getQuantity(), Integer::sum);
	            }
	        }

	        List<DefectTotals> topDefects = defectMap.entrySet().stream()
	                .map(e -> new DefectTotals(e.getKey(), e.getValue()))
	                .sorted((a, b) -> Integer.compare(b.quantity(), a.quantity()))
	                .limit(5)
	                .toList();

	        double scrapPercent = overall[0] == 0 ? 0 : Math.round(overall[3] * 10000.0 / overall[0]) / 100.0;

	        return new ShiftReport(
	                date,
	                shift,
	                overall[0],
	                overall[1],
	                overall[2],
	                overall[3],
	                scrapPercent,
	                toList(byStage),
	                toList(byMachine),
	                toList(byOperator),
	                topDefects);
	    }

	    private void add(int[] t, StageLog log) {
	        t[0] += log.getInputQuantity();
	        t[1] += log.getGoodQuantity();
	        t[2] += log.getRepairQuantity();
	        t[3] += log.getScrapQuantity();
	    }

	    private List<Totals> toList(Map<String, int[]> map) {
	        List<Totals> list = new ArrayList<>();
	        for (Map.Entry<String, int[]> e : map.entrySet()) {
	            int[] t = e.getValue();
	            list.add(new Totals(e.getKey(), t[0], t[1], t[2], t[3]));
	        }
	        return list;
	    }
}
