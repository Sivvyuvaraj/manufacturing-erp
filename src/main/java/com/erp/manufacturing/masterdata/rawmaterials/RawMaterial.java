package com.erp.manufacturing.masterdata.rawmaterials;

import com.erp.manufacturing.common.UnitofMeasure;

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
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "raw_materials")
public class RawMaterial{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false, unique = true)
	private String materialCode;

	@NotBlank
	@Column(nullable = false)
	private String name;

	@Enumerated(EnumType.STRING)
	@NotBlank
	@Column(nullable = false)
	private UnitofMeasure unit;

	@NotNull
	@PositiveOrZero
	@Column(nullable = false)
	private Double stockQuantity;

	@NotNull
	@PositiveOrZero
	@Column(nullable = false)
	private Double reorderLevel;

}
