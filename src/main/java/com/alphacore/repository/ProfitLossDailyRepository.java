package com.alphacore.repository;

import com.alphacore.model.ProfitLossDaily;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ProfitLossDailyRepository extends JpaRepository<ProfitLossDaily, Long> {

    // Week
    @Query("SELECT p FROM ProfitLossDaily p WHERE p.customerId = :customerId AND p.logDate >= :fromDate ORDER BY p.logDate DESC")
    List<ProfitLossDaily> findByCustomerIdAndDateRange(
        @Param("customerId") UUID customerId,
        @Param("fromDate") LocalDate fromDate
    );

    // Custom date range
    @Query("SELECT p FROM ProfitLossDaily p WHERE p.customerId = :customerId AND p.logDate BETWEEN :from AND :to ORDER BY p.logDate DESC")
    List<ProfitLossDaily> findByCustomerIdBetweenDates(
        @Param("customerId") UUID customerId,
        @Param("from") LocalDate from,
        @Param("to") LocalDate to
    );
}