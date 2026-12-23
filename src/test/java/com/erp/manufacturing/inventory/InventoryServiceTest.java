package com.erp.manufacturing.inventory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erp.manufacturing.bom.BomItem;
import com.erp.manufacturing.bom.BomItemRepository;
import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.masterdata.product.Product;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterial;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterialRepository;
import com.erp.manufacturing.production.Order.ProductionOrder;
import com.erp.manufacturing.production.Stage.StageLog;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {

	@Mock
	RawMaterialRepository rawRepo;
	@Mock
	StockTransactionRepository txRepo;
	@Mock
	BomItemRepository bomRepo;

	@InjectMocks
	InventoryService service;

	@Test
	void shouldThrowWhenStockIsInsufficient() {

		Product product = new Product();
		product.setId(1L);

		ProductionOrder order = new ProductionOrder();
		order.setProduct(product);

		RawMaterial tread = new RawMaterial();
		tread.setName("Tread Rubber");
		tread.setStockQuantity(10.0);

		BomItem item = new BomItem();
		item.setRawMaterial(tread);
		item.setQuantityPerTyre(9.0);

		when(bomRepo.findByProductId(1L)).thenReturn(List.of(item));

		assertThrows(BadRequestException.class, () -> service.consumeForMixing(new StageLog(), order, 2));

		verify(rawRepo, never()).save(any());
		verify(txRepo, never()).save(any());
	}
    @Test
    void shouldDeductStockWhenSufficient() {

        Product product = new Product();
        product.setId(1L);

        ProductionOrder order = new ProductionOrder();
        order.setProduct(product);
        order.setOrderNumber("PO-TEST-01");

        RawMaterial tread = new RawMaterial();
        tread.setName("Tread Rubber");
        tread.setStockQuantity(100.0);

        BomItem item = new BomItem();
        item.setRawMaterial(tread);
        item.setQuantityPerTyre(9.0);

        when(bomRepo.findByProductId(1L)).thenReturn(List.of(item));

        service.consumeForMixing(new StageLog(), order, 2);

        assertEquals(82.0, tread.getStockQuantity());
        verify(rawRepo).save(tread);
        verify(txRepo).save(any());
    }
}
