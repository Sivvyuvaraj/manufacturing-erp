package com.erp.manufacturing.quality;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.production.Stage.StageLog;
import com.erp.manufacturing.production.Stage.StageLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DefectService {

	private final DefectRepository defectRepo;
	private final StageLogRepository logRepo;

	public Defect create(DefectRequest req) {
		StageLog log = logRepo.findById(req.stageLogId())
				.orElseThrow(() -> new ResourceNotFoundException("Stage log not found: " + req.stageLogId()));

		if (!req.defectType().isValidFor(log.getStage())) {
			throw new BadRequestException(req.defectType() + " is not valid for " + log.getStage());
		}

		int limit = req.category() == DefectCategory.SCRAP
				? log.getTotalScrapQuantity()
				: log.getRepairQuantity();

		int recorded = 0;
		for (Defect d : defectRepo.findByStageLogIdAndCategory(log.getId(), req.category())) {
			recorded += d.getQuantity();
		}

		if (recorded + req.quantity() > limit) {
			throw new BadRequestException(
					"Only " + (limit - recorded) + " more can be recorded as " + req.category() + " for this stage log");
		}

		Defect defect = new Defect();
		defect.setStageLog(log);
		defect.setDefectType(req.defectType());
		defect.setCategory(req.category());
		defect.setQuantity(req.quantity());
		defect.setRemarks(req.remarks());

		return defectRepo.save(defect);
	}

	public List<Defect> getByStageLog(Long stageLogId) {
		if (!logRepo.existsById(stageLogId)) {
			throw new ResourceNotFoundException("Stage log not found: " + stageLogId);
		}
		return defectRepo.findByStageLogId(stageLogId);
	}
}