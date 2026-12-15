package com.erp.manufacturing.production.Summary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/production-orders")
@RequiredArgsConstructor
public class OrderSummaryController {

    private final OrderSummaryService service;

    @GetMapping("/{id}/summary")
    public OrderSummary getSummary(@PathVariable Long id) {
        return service.getSummary(id);
    }
}