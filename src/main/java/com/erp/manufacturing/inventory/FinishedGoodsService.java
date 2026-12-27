package com.erp.manufacturing.inventory;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.masterdata.product.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FinishedGoodsService {
	 private final FinishedGoodsRepository finishedRepo;

	    public void addStock(Product product, int pieces) {
	        if (pieces <= 0) {
	            return;
	        }
	       
	        FinishedGoods stock = finishedRepo.findByProductId(product.getId())
	                .orElseGet(() -> {
	                    FinishedGoods newStock = new FinishedGoods();
	                    newStock.setProduct(product);
	                    return newStock;
	                });

	        stock.setQuantity(stock.getQuantity() + pieces);
	        finishedRepo.save(stock);
	    }
	    public List<FinishedGoods> getAll() {
            return finishedRepo.findAll();
        }
}
