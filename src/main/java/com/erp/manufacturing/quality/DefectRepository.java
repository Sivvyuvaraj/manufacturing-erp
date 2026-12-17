package com.erp.manufacturing.quality;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DefectRepository extends JpaRepository<Defect, Long> {


    List<Defect> findByStageLogId(Long stageLogId);

    List<Defect> findByStageLogIdAndCategory(Long stageLogId, DefectCategory category);
}
