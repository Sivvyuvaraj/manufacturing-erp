package com.erp.manufacturing.masterdata.machine;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "machines")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String machineCode;

    @NotBlank
    @Column(nullable = false)
    private String name;

    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MachineType type;

    private String location;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer capacityPerHour;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MachineStatus status;
}
