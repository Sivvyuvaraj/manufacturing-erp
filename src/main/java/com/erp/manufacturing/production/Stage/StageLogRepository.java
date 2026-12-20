package com.erp.manufacturing.production.Stage;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StageLogRepository extends JpaRepository<StageLog, Long>{

    List<StageLog> findByOrderId(Long orderId);

    List<StageLog> findByOrderIdAndStage(Long orderId, StageName stage);
    List<StageLog> findByShiftAndLoggedAtBetween(Shift shift, LocalDateTime from, LocalDateTime to);
}
