package com.erp.manufacturing.production.Summary;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Order.ProductionOrderRepository;
import com.erp.manufacturing.production.Stage.StageLog;
import com.erp.manufacturing.production.Stage.StageLogRepository;
import com.erp.manufacturing.production.Stage.StageName;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderSummaryService {

    private final ProductionOrderRepository orderRepo;
    private final StageLogRepository logRepo;

    public OrderSummary getSummary(Long orderId) {
        ProductionOrder order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Production order not found: " + orderId));

        List<StageLog> logs = logRepo.findByOrderId(orderId);
        List<StageSummary> stages = new ArrayList<>();
        int packedGood = 0;

        for (StageName stage : StageName.values()) {
            int input = 0, good = 0, scrap = 0, inRepair = 0;

            for (StageLog log : logs) {
                if (log.getStage() != stage) {
                    continue;
                }
                input += log.getInputQuantity();
                good += log.getTotalGoodQuantity();
                scrap += log.getTotalScrapQuantity();

                boolean repairResultAdded = log.getRepairedGoodQuantity() + log.getRepairedScrapQuantity() > 0;
                if (!repairResultAdded) {
                    inRepair += log.getRepairQuantity();
                }
            }

            if (stage == StageName.PACKING) {
                packedGood = good;
            }
            stages.add(new StageSummary(stage, input, good, scrap, inRepair));
        }

        return new OrderSummary(
                order.getId(),
                order.getOrderNumber(),
                order.getProduct().getName(),
                order.getQuantity(),
                order.getDeliveryDate(),
                order.getTargetCompletionDate(),
                order.getStatus(),
                stages,
                packedGood,
                order.getQuantity() - packedGood);
    }
}
