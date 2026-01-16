package com.inventory.management.repository;

import com.inventory.management.model.InventoryMovement;
import com.inventory.management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {

    List<InventoryMovement> findByProduct(Product product);

    List<InventoryMovement> findByProductId(Long productId);

    List<InventoryMovement> findByMovementType(String movementType);

    List<InventoryMovement> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT im FROM InventoryMovement im WHERE im.product.id = :productId " +
           "AND im.timestamp BETWEEN :start AND :end")
    List<InventoryMovement> findByProductIdAndTimestampBetween(
            @Param("productId") Long productId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);

    @Query("SELECT im FROM InventoryMovement im WHERE im.product.id = :productId " +
           "ORDER BY im.timestamp DESC")
    List<InventoryMovement> findRecentMovementsByProductId(@Param("productId") Long productId);
}
