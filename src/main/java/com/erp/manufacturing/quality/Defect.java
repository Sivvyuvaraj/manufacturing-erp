package com.erp.manufacturing.quality;

import java.time.LocalDateTime;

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
@Table(name = "defects")
@Getter
@Setter
public class Defect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "stage_log_id", nullable = false)
    private StageLog stageLog;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DefectType defectType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DefectCategory category;

    @Column(nullable = false)
    private int quantity;

    private String remarks;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}