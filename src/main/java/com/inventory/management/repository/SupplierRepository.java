package com.inventory.management.repository;

import com.inventory.management.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    Optional<Supplier> findByEmail(String email);

    List<Supplier> findByNameContainingIgnoreCase(String name);

    @Query("SELECT s FROM Supplier s ORDER BY s.averageLeadTimeDays ASC")
    List<Supplier> findAllOrderByAverageLeadTimeDays();

    boolean existsByEmail(String email);
}
