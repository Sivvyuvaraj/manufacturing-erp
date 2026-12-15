package com.erp.manufacturing.production.Summary;

import java.time.LocalDate;
import java.util.List;

import com.erp.manufacturing.production.Order.OrderStatus;

public record OrderSummary(  Long orderId,
        String orderNumber,
        String productName,
        int quantity,
        LocalDate deliveryDate,
        LocalDate targetCompletionDate,
        OrderStatus status,
        List<StageSummary> stages,
        int packedGood,
        int pending) {

}
