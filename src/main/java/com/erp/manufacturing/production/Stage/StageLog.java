package com.erp.manufacturing.production.Stage;

import java.time.LocalDateTime;

import com.erp.manufacturing.masterdata.machine.Machine;
import com.erp.manufacturing.production.Order.ProductionOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stage_logs")
@Getter
@Setter
public class StageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private ProductionOrder order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StageName stage;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;
    

    @Enumerated(EnumType.STRING)
    private Shift shift;

    @NotBlank
    private String operatorName;

    @Column(nullable = false)
    private int inputQuantity;

    @Column(nullable = false)
    private int goodQuantity;

    @Column(nullable = false)
    private int repairQuantity;

    @Column(nullable = false)
    private int scrapQuantity;

    @Column(nullable = false)
    private int repairedGoodQuantity;

    @Column(nullable = false)
    private int repairedScrapQuantity;

    @Column(nullable = false, updatable = false)
    private LocalDateTime loggedAt = LocalDateTime.now();

    public int getTotalGoodQuantity() {
        return goodQuantity + repairedGoodQuantity;
    }

    public int getTotalScrapQuantity() {
        return scrapQuantity + repairedScrapQuantity;
    }

    public int getPendingQuantity() {
        return order.getQuantity() - getTotalGoodQuantity();
    }
}