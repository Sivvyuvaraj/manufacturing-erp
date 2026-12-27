package com.erp.manufacturing.inventory;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;
    private final FinishedGoodsService finishedGoodsService;

    @PostMapping("/stock-in")
    public ResponseEntity<StockTransaction> stockIn(@Valid @RequestBody StockRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.stockIn(req));
    }

    @GetMapping("/transactions")
    public List<TransactionResponse> transactions(@RequestParam(required = false) Long materialId) {
        return service.getTransactions(materialId).stream()
                .map(TransactionResponse::from)
                .toList();
    }
    @GetMapping("/finished-goods")
    public List<FinishedGoodsResponse> finishedGoods() {
        return finishedGoodsService.getAll().stream()
                .map(FinishedGoodsResponse::from)
                .toList();
    }
}
