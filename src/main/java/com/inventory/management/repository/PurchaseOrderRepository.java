package com.inventory.management.repository;

import com.inventory.management.model.PurchaseOrder;
import com.inventory.management.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findBySupplier(Supplier supplier);

    List<PurchaseOrder> findBySupplierId(Long supplierId);

    List<PurchaseOrder> findByStatus(String status);

    List<PurchaseOrder> findByOrderDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT po FROM PurchaseOrder po WHERE po.status = :status " +
           "ORDER BY po.orderDate DESC")
    List<PurchaseOrder> findByStatusOrderByOrderDateDesc(@Param("status") String status);

    @Query("SELECT po FROM PurchaseOrder po WHERE po.expectedDelivery <= :date " +
           "AND po.status NOT IN ('RECEIVED', 'CANCELLED')")
    List<PurchaseOrder> findOverdueOrders(@Param("date") LocalDate date);

    @Query("SELECT COUNT(po) FROM PurchaseOrder po WHERE po.status = 'PENDING'")
    long countPendingOrders();
}
