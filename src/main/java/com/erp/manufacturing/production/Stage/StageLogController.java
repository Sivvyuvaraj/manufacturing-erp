package com.erp.manufacturing.production.Stage;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/stage-logs")
@RequiredArgsConstructor
public class StageLogController {

    private final StageLogService service;

    @PostMapping
    public ResponseEntity<StageLog> create(@Valid @RequestBody StageLogRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping("/order/{orderId}")
    public List<StageLog> getByOrder(@PathVariable Long orderId) {
        return service.getByOrder(orderId);
    }
    @PutMapping("/{id}/repair-result")
    public StageLog addRepairResult(@PathVariable Long id,
            @Valid @RequestBody RepairResultRequest request) {
        return service.addRepairResult(id, request);
    }
}
