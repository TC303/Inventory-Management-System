package com.inventory.management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reorder_configurations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReorderConfiguration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    @NotNull(message = "Product is required")
    private Product product;

    @Column(name = "moving_average_days", nullable = false)
    @NotNull(message = "Moving average days is required")
    @Min(value = 1, message = "Moving average days must be at least 1")
    @Max(value = 365, message = "Moving average days must not exceed 365")
    private Integer movingAverageDays;

    @Column(name = "safety_stock_multiplier", nullable = false, precision = 4, scale = 2)
    @NotNull(message = "Safety stock multiplier is required")
    @DecimalMin(value = "0.0", message = "Safety stock multiplier cannot be negative")
    @DecimalMax(value = "10.0", message = "Safety stock multiplier must not exceed 10.0")
    private BigDecimal safetyStockMultiplier;

    @Column(name = "min_order_quantity", nullable = false)
    @NotNull(message = "Minimum order quantity is required")
    @Min(value = 1, message = "Minimum order quantity must be at least 1")
    private Integer minOrderQuantity;

    @Column(name = "max_order_quantity", nullable = false)
    @NotNull(message = "Maximum order quantity is required")
    @Min(value = 1, message = "Maximum order quantity must be at least 1")
    private Integer maxOrderQuantity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
