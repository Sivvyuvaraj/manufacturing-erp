package com.erp.manufacturing.production.Stage;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.masterdata.machine.Machine;
import com.erp.manufacturing.masterdata.machine.MachineRepository;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Order.ProductionOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StageLogService {

    private final StageLogRepository logRepo;
    private final ProductionOrderRepository orderRepo;
    private final MachineRepository machineRepo;

    public StageLog create(StageLogRequest req) {
        ProductionOrder order = orderRepo.findById(req.orderId())
                .orElseThrow(() -> new ResourceNotFoundException("Production order not found: " + req.orderId()));

        int total = req.goodQuantity() + req.repairQuantity() + req.scrapQuantity();
        if (total != req.inputQuantity()) {
            throw new BadRequestException("good + repair + scrap must equal input quantity");
        }

        Machine machine = null;
        if (req.machineId() != null) {
            machine = machineRepo.findById(req.machineId())
                    .orElseThrow(() -> new ResourceNotFoundException("Machine not found: " + req.machineId()));
        }
        if (req.stage() == StageName.CURING_PRESS
                && (machine == null || !"CURING_PRESS".equals(machine.getType()))) {
            throw new BadRequestException("A curing press machineId is required for CURING_PRESS stage");
        }

        int available = availableQuantity(order, req.stage());
        if (req.inputQuantity() > available) {
            throw new BadRequestException("Only " + available + " available for " + req.stage());
        }

        StageLog log = new StageLog();
        log.setOrder(order);
        log.setStage(req.stage());
        log.setMachine(machine);
        log.setInputQuantity(req.inputQuantity());
        log.setGoodQuantity(req.goodQuantity());
        log.setRepairQuantity(req.repairQuantity());
        log.setScrapQuantity(req.scrapQuantity());
        return logRepo.save(log);
    }

    public List<StageLog> getByOrder(Long orderId) {
        return logRepo.findByOrderId(orderId);
    }

    private int availableQuantity(ProductionOrder order, StageName stage) {
        int incoming = order.getQuantity();

        if (stage.ordinal() > 0) {
            StageName previous = StageName.values()[stage.ordinal() - 1];
            incoming = 0;
            for (StageLog log : logRepo.findByOrderIdAndStage(order.getId(), previous)) {
                incoming += log.getGoodQuantity();
            }
        }

        for (StageLog log : logRepo.findByOrderIdAndStage(order.getId(), stage)) {
            incoming += log.getRepairQuantity() - log.getInputQuantity();
        }
        return incoming;
    }
}
