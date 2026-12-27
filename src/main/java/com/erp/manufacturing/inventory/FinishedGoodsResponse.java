package com.erp.manufacturing.inventory;

public record FinishedGoodsResponse(String productName, Integer quantity, String unit) {

    public static FinishedGoodsResponse from(FinishedGoods f) {
        return new FinishedGoodsResponse(
                f.getProduct().getName(),
                f.getQuantity(),
                f.getProduct().getUnit());
    }
}