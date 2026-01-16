package com.inventory.management.repository;

import com.inventory.management.model.ReorderConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReorderConfigurationRepository extends JpaRepository<ReorderConfiguration, Long> {

    Optional<ReorderConfiguration> findByProductId(Long productId);

    @Query("SELECT rc FROM ReorderConfiguration rc WHERE rc.product.id = :productId")
    Optional<ReorderConfiguration> findConfigurationByProductId(@Param("productId") Long productId);

    boolean existsByProductId(Long productId);

    void deleteByProductId(Long productId);
}
