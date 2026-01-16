package com.inventory.management.repository;

import com.inventory.management.model.PurchaseOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {

    List<PurchaseOrderItem> findByPurchaseOrderId(Long purchaseOrderId);

    List<PurchaseOrderItem> findByProductId(Long productId);

    @Query("SELECT poi FROM PurchaseOrderItem poi WHERE poi.purchaseOrder.id = :orderId")
    List<PurchaseOrderItem> findItemsByPurchaseOrderId(@Param("orderId") Long orderId);

    @Query("SELECT poi FROM PurchaseOrderItem poi WHERE poi.product.id = :productId " +
           "AND poi.purchaseOrder.status = 'ORDERED'")
    List<PurchaseOrderItem> findPendingItemsByProductId(@Param("productId") Long productId);
}
