package com.alphacore.repository;

import com.alphacore.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CustomerStatusRepository extends JpaRepository<Device, UUID> {

    @Query(value = """
        SELECT
            to_char(to_timestamp(sub.ts / 1000), 'DD-MM-YYYY') AS logDate,
            COUNT(CASE WHEN LOWER(sub.str_v) = 'normal' THEN 1 END),
            COUNT(CASE WHEN LOWER(sub.str_v) IN ('full leak','leak') THEN 1 END),
            COUNT(CASE WHEN LOWER(sub.str_v) = 'partial leak' THEN 1 END),
            COUNT(CASE WHEN LOWER(sub.str_v) = 'blocked' THEN 1 END)
        FROM (
            SELECT DISTINCT ON (kv.entity_id, DATE(to_timestamp(kv.ts / 1000)))
                kv.entity_id,
                kv.ts,
                kv.str_v
            FROM ts_kv kv
            JOIN key_dictionary kd ON kd.key_id = kv.key
            JOIN device d ON d.id = kv.entity_id
            JOIN customer c ON c.id = d.customer_id
            WHERE kd.key = 'trap_status'
              AND c.id = :customerId
              AND DATE(to_timestamp(kv.ts / 1000)) BETWEEN CAST(:from AS DATE) AND CAST(:to AS DATE)
            ORDER BY kv.entity_id, DATE(to_timestamp(kv.ts / 1000)), kv.ts DESC
        ) sub
        GROUP BY to_char(to_timestamp(sub.ts / 1000), 'DD-MM-YYYY')
        ORDER BY logDate ASC
    """, nativeQuery = true)
    List<Object[]> getCustomerStatusByDate(
        @Param("customerId") UUID customerId,
        @Param("from") String from,
        @Param("to") String to
    );
}