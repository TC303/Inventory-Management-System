package com.inventory.management.repository;

import com.inventory.management.model.SalesData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SalesDataRepository extends JpaRepository<SalesData, Long> {

    List<SalesData> findByProductId(Long productId);

    List<SalesData> findBySaleDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT sd FROM SalesData sd WHERE sd.product.id = :productId " +
           "AND sd.saleDate BETWEEN :start AND :end")
    List<SalesData> findByProductIdAndSaleDateBetween(
            @Param("productId") Long productId,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);

    @Query("SELECT SUM(sd.quantitySold) FROM SalesData sd WHERE sd.product.id = :productId " +
           "AND sd.saleDate BETWEEN :start AND :end")
    Long sumQuantitySoldByProductIdAndDateRange(
            @Param("productId") Long productId,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);

    @Query("SELECT AVG(sd.quantitySold) FROM SalesData sd WHERE sd.product.id = :productId " +
           "AND sd.saleDate >= :startDate")
    Double calculateAverageDailySales(
            @Param("productId") Long productId,
            @Param("startDate") LocalDate startDate);

    @Query("SELECT sd.product.id, SUM(sd.quantitySold) as total " +
           "FROM SalesData sd WHERE sd.saleDate BETWEEN :start AND :end " +
           "GROUP BY sd.product.id ORDER BY total DESC")
    List<Object[]> findTopSellingProducts(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);
}
