package com.erp.manufacturing.inventory;

import java.time.LocalDateTime;

import com.erp.manufacturing.masterdata.rawmaterials.RawMaterial;
import com.erp.manufacturing.production.Stage.StageLog;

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
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stock_transactions")
@Getter
@Setter
public class StockTransaction {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(optional = false)
	    @JoinColumn(name = "raw_material_id", nullable = false)
	    private RawMaterial rawMaterial;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private StockTransactionType type;

	    @Column(nullable = false)
	    private Double quantity;

	    
	    @ManyToOne
	    @JoinColumn(name = "stage_log_id")
	    private StageLog stageLog;

	    private String remarks;

	    @Column(nullable = false, updatable = false)
	    private LocalDateTime createdAt = LocalDateTime.now();
}
