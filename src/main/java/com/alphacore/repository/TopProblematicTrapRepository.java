package com.alphacore.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.alphacore.model.Device;

@org.springframework.stereotype.Repository
public interface TopProblematicTrapRepository extends JpaRepository<Device, UUID> {

    @Query(value = """
        SELECT
            CASE
                WHEN a.type = 'trap_blocked' THEN 'Blocked'
                WHEN a.type = 'trap_fullleak' THEN 'Leak'
                WHEN a.type = 'SteamTrapPartialLeak' THEN 'Partial Leak'
                ELSE a.type
            END AS problem_type,

            d.id AS device_id,
            d.name AS device_name,

            COUNT(DISTINCT a.id) AS problem_count

        FROM alarm a

        JOIN entity_alarm ea
            ON ea.alarm_id = a.id

        JOIN device d
            ON d.id = ea.entity_id

        JOIN customer c
            ON c.id = d.customer_id

        WHERE c.id = :customerId

        GROUP BY
            a.type,
            d.id,
            d.name

        ORDER BY
            a.type,
            COUNT(DISTINCT a.id) DESC
        """,
        nativeQuery = true)
    List<Object[]> getTopProblematicTraps(
            @Param("customerId") UUID customerId);

}