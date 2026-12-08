package com.erp.manufacturing.bom;

import com.erp.manufacturing.masterdata.product.Product;
import com.erp.manufacturing.masterdata.rawmaterials.RawMaterial;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bom_items", uniqueConstraints = @UniqueConstraint(columnNames = { "product_id", "raw_material_id" }))
@Getter
@Setter
@NoArgsConstructor
public class BomItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "product_id")
	private Product product;

	@ManyToOne(optional = false)
	@JoinColumn(name = "raw_material_id")
	private RawMaterial rawMaterial;

	@Column(nullable = false)
	private Double quantityPerTyre;
}
