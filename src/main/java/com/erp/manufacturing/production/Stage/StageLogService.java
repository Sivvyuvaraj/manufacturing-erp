package com.erp.manufacturing.production.Stage;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.inventory.FinishedGoodsService; 
import com.erp.manufacturing.inventory.InventoryService;
import com.erp.manufacturing.masterdata.machine.Machine;
import com.erp.manufacturing.masterdata.machine.MachineRepository;
import com.erp.manufacturing.masterdata.machine.MachineStatus;
import com.erp.manufacturing.production.Order.OrderStatus;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Order.ProductionOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StageLogService {

	private final StageLogRepository logRepo;
	private final ProductionOrderRepository orderRepo;
	private final MachineRepository machineRepo;
	private final InventoryService inventoryService;
	private final FinishedGoodsService finishedGoodsService; 

	@Transactional
	public StageLog create(StageLogRequest req) {
		ProductionOrder order = orderRepo.findById(req.orderId())
				.orElseThrow(() -> new ResourceNotFoundException("Production order not found: " + req.orderId()));

		if (order.getStatus() == OrderStatus.CANCELLED) {
			throw new BadRequestException("Order is cancelled");
		}

		int total = req.goodQuantity() + req.repairQuantity() + req.scrapQuantity();
		if (total != req.inputQuantity()) {
			throw new BadRequestException("good + repair + scrap must equal input quantity");
		}

		Machine machine = machineRepo.findById(req.machineId())
				.orElseThrow(() -> new ResourceNotFoundException("Machine not found: " + req.machineId()));

		if (!req.stage().name().equals(machine.getType().name())) {
			throw new BadRequestException(
					"Machine " + machine.getMachineCode() + " is not a " + req.stage() + " machine");
		}

		if (machine.getStatus() == MachineStatus.BREAKDOWN || machine.getStatus() == MachineStatus.MAINTENANCE) {
			throw new BadRequestException("Machine " + machine.getMachineCode() + " is " + machine.getStatus());
		}

		int available = availableQuantity(order, req.stage());
		if (req.inputQuantity() > available) {
			throw new BadRequestException("Only " + available + " available for " + req.stage());
		}

		StageLog log = new StageLog();
		log.setOrder(order);
		log.setStage(req.stage());
		log.setMachine(machine);
		log.setShift(req.shift());
		log.setOperatorName(req.operatorName().trim());
		log.setInputQuantity(req.inputQuantity());
		log.setGoodQuantity(req.goodQuantity());
		log.setRepairQuantity(req.repairQuantity());
		log.setScrapQuantity(req.scrapQuantity());

		StageLog saved = logRepo.save(log);

		if (req.stage() == StageName.MIXING) {
			inventoryService.consumeForMixing(saved, order, req.inputQuantity());
		}


		if (req.stage() == StageName.PACKING) {
			finishedGoodsService.addStock(order.getProduct(), req.goodQuantity());
		}

		updateOrderStatus(order);
		return saved;
	}

	public List<StageLog> getByOrder(Long orderId) {
		return logRepo.findByOrderId(orderId);
	}

	@Transactional
	public StageLog addRepairResult(Long id, RepairResultRequest request) {
		StageLog log = logRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Stage log not found: " + id));

		if (log.getOrder().getStatus() == OrderStatus.CANCELLED) {
			throw new BadRequestException("Order is cancelled");
		}

		if (log.getRepairQuantity() == 0) {
			throw new BadRequestException("No pieces were sent for repair");
		}

		if (log.getRepairedGoodQuantity() + log.getRepairedScrapQuantity() > 0) {
			throw new BadRequestException("Repair result already added");
		}

		if (request.repairedGood() + request.repairedScrap() != log.getRepairQuantity()) {
			throw new BadRequestException("Good + scrap must equal " + log.getRepairQuantity());
		}

		log.setRepairedGoodQuantity(request.repairedGood());
		log.setRepairedScrapQuantity(request.repairedScrap());

		StageLog saved = logRepo.save(log);

		
		if (log.getStage() == StageName.PACKING) {
			finishedGoodsService.addStock(log.getOrder().getProduct(), request.repairedGood());
		}

		updateOrderStatus(log.getOrder());
		return saved;
	}

	private void updateOrderStatus(ProductionOrder order) {
		int packedGood = 0;
		for (StageLog l : logRepo.findByOrderIdAndStage(order.getId(), StageName.PACKING)) {
			packedGood += l.getTotalGoodQuantity();
		}

		if (packedGood >= order.getQuantity()) {
			order.setStatus(OrderStatus.COMPLETED);
		} else if (order.getStatus() == OrderStatus.CREATED) {
			order.setStatus(OrderStatus.IN_PRODUCTION);
		}
		orderRepo.save(order);
	}

	private int availableQuantity(ProductionOrder order, StageName stage) {
		int available = order.getQuantity();

		if (stage.ordinal() == 0) {
			for (StageLog log : logRepo.findByOrderId(order.getId())) {
				available += log.getTotalScrapQuantity();
			}
		} else {
			StageName previous = StageName.values()[stage.ordinal() - 1];
			available = 0;
			for (StageLog log : logRepo.findByOrderIdAndStage(order.getId(), previous)) {
				available += log.getTotalGoodQuantity();
			}
		}

		for (StageLog log : logRepo.findByOrderIdAndStage(order.getId(), stage)) {
			available -= log.getInputQuantity();
		}
		return available;
	}
}