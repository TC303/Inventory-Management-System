package com.inventory.management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_movements")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @NotNull(message = "Product is required")
    private Product product;

    @Column(name = "movement_type", nullable = false, length = 50)
    @NotBlank(message = "Movement type is required")
    @Pattern(regexp = "IN|OUT|ADJUSTMENT|RETURN|DAMAGE",
             message = "Movement type must be IN, OUT, ADJUSTMENT, RETURN, or DAMAGE")
    private String movementType;

    @Column(nullable = false)
    @NotNull(message = "Quantity is required")
    private Integer quantity;

    @Column(nullable = false)
    @NotNull(message = "Timestamp is required")
    private LocalDateTime timestamp;

    @Column(name = "reference_number", length = 100)
    @Size(max = 100, message = "Reference number must not exceed 100 characters")
    private String referenceNumber;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }
}
