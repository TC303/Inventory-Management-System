package com.inventory.management.repository;

import com.inventory.management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByNameContainingIgnoreCase(String name);

    @Query("SELECT p FROM Product p WHERE p.currentStock <= p.reorderPoint")
    List<Product> findProductsBelowReorderPoint();

    @Query("SELECT p FROM Product p WHERE p.currentStock <= p.safetyStock")
    List<Product> findProductsBelowSafetyStock();

    @Query("SELECT COUNT(p) FROM Product p WHERE p.currentStock <= p.reorderPoint")
    long countProductsBelowReorderPoint();

    boolean existsBySku(String sku);
}
