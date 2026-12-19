package com.erp.manufacturing.production.Order;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.manufacturing.exception.BadRequestException;
import com.erp.manufacturing.exception.DuplicateResourceException;
import com.erp.manufacturing.exception.ResourceNotFoundException;
import com.erp.manufacturing.masterdata.product.Product;
import com.erp.manufacturing.masterdata.product.ProductRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ProductionOrderService {

    private final ProductionOrderRepository orderRepo;
    private final ProductRepository productRepo;

    public ProductionOrder create(ProductionOrderRequest req) {
        Product product = productRepo.findById(req.productId())
            .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + req.productId()));

        if (orderRepo.existsByOrderNumber(req.orderNumber())) {
            throw new DuplicateResourceException("Order number already exists: " + req.orderNumber());
        }

        LocalDate target = req.deliveryDate().minusDays(2);
        if (target.isBefore(LocalDate.now())) {
            throw new BadRequestException(
                "Delivery date too early. Production must finish 2 days before delivery.");
        }

        ProductionOrder order = new ProductionOrder();
        order.setOrderNumber(req.orderNumber());
        order.setProduct(product);
        order.setQuantity(req.quantity());
        order.setDeliveryDate(req.deliveryDate());
        order.setTargetCompletionDate(target);
        return orderRepo.save(order);
    }
    public List<ProductionOrder> getAll() {
        return orderRepo.findAll();
    }

    public ProductionOrder getById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Production order not found: " + id));
    }

    public void delete(Long id) {
        orderRepo.delete(getById(id));
    }
    @Transactional
    public ProductionOrder cancel(Long id) {
        ProductionOrder order = getById(id);

        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new BadRequestException("Completed order cannot be cancelled");
        }
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new BadRequestException("Order is already cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
        return orderRepo.save(order);
    }
}
