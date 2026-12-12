package com.erp.manufacturing.production.Order;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.erp.manufacturing.masterdata.product.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "production_orders")
public class ProductionOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String orderNumber;

	@ManyToOne(optional = false)
	@JoinColumn(name = "product_id")
	private Product product;

	@Column(nullable = false)
	private Integer quantity;

	@Column(nullable = false)
	private LocalDate deliveryDate;

	@Column(nullable = false)
	private LocalDate targetCompletionDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private OrderStatus status;

	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@PrePersist
	void onCreate() {
		this.createdAt = LocalDateTime.now();
		if (this.status == null) {
			this.status = OrderStatus.CREATED;
		}
	}

	public String getBucket() {
		if (deliveryDate == null) {
			return null;
		}
		int day = deliveryDate.getDayOfMonth();
		if (day <= 10)
			return "1-10";
		if (day <= 20)
			return "11-20";
		return "21-31";
	}
}