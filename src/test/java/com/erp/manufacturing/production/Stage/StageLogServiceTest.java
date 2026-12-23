package com.erp.manufacturing.production.Stage;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erp.manufacturing.inventory.InventoryService;
import com.erp.manufacturing.masterdata.machine.Machine;
import com.erp.manufacturing.masterdata.machine.MachineRepository;
import com.erp.manufacturing.masterdata.machine.MachineStatus;
import com.erp.manufacturing.masterdata.machine.MachineType;
import com.erp.manufacturing.production.Order.OrderStatus;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Order.ProductionOrderRepository;
import com.erp.manufacturing.production.Stage.Shift;
import com.erp.manufacturing.production.Stage.StageLog;
import com.erp.manufacturing.production.Stage.StageLogRepository;
import com.erp.manufacturing.production.Stage.StageLogRequest;
import com.erp.manufacturing.production.Stage.StageLogService;
import com.erp.manufacturing.production.Stage.StageName;

@ExtendWith(MockitoExtension.class)
public class StageLogServiceTest {
	@Mock StageLogRepository logRepo;
    @Mock ProductionOrderRepository orderRepo;
    @Mock MachineRepository machineRepo;
    @Mock InventoryService inventoryService;

    @InjectMocks StageLogService service;

    private ProductionOrder setup(MachineType type) {
        ProductionOrder order = new ProductionOrder();
        order.setId(1L);
        order.setQuantity(10);
        order.setStatus(OrderStatus.CREATED);

        Machine machine = new Machine();
        machine.setType(type);
        machine.setStatus(MachineStatus.ACTIVE);

        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));
        when(machineRepo.findById(1L)).thenReturn(Optional.of(machine));
        when(logRepo.save(any(StageLog.class))).thenAnswer(i -> i.getArgument(0));
        return order;
    }

    private StageLogRequest request(StageName stage) {
        return new StageLogRequest(1L, stage, 1L, Shift.A, "Siva", 2, 2, 0, 0);
    }

    @Test
    void shouldConsumeStockInMixingStage() {
        ProductionOrder order = setup(MachineType.MIXING);

        StageLog saved = service.create(request(StageName.MIXING));

        verify(inventoryService).consumeForMixing(saved, order, 2);
    }

    @Test
    void shouldNotConsumeStockInExtrusionStage() {
        setup(MachineType.EXTRUSION);

        StageLog mixingLog = new StageLog();
        mixingLog.setGoodQuantity(2);
        lenient().when(logRepo.findByOrderIdAndStage(1L, StageName.MIXING))
                .thenReturn(List.of(mixingLog));

        service.create(request(StageName.EXTRUSION));

        verify(inventoryService, never()).consumeForMixing(any(), any(), anyInt());
    }
}
