package com.alphacore.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.alphacore.model.Device;

@org.springframework.stereotype.Repository
public interface ProfitLossRepository
        extends JpaRepository<Device, UUID> {

	@Query(value = """

			SELECT
    c.id AS customer_id,
    c.title AS customer_name,

    SUM(
        CASE
            WHEN kd.key = 'steam_loss_kg_day'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
            ELSE 0
        END
    ) AS steam_loss,

    SUM(
        CASE
            WHEN kd.key = 'cost_loss_day'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
            ELSE 0
        END
    ) AS cost_impact,

    SUM(
        CASE
            WHEN kd.key = 'steam_saved_kg'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
            ELSE 0
        END
    ) AS steam_saved,

    SUM(
        CASE
            WHEN kd.key = 'cost_saved'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
            ELSE 0
        END
    ) AS cost_saved,

    MAX(
        CASE
            WHEN kd.key = 'cost_per_kg'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
        END
    ) AS cost_per_kg,

    MAX(
        CASE
            WHEN kd.key = 'steam_pressure'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
        END
    ) AS pressure,

    MAX(
        CASE
            WHEN kd.key = 'orifice_diameter'
            THEN COALESCE(kv.dbl_v, kv.long_v, 0)
        END
    ) AS diameter

FROM ts_kv kv
JOIN key_dictionary kd
    ON kd.key_id = kv.key
JOIN device d
    ON d.id = kv.entity_id
JOIN customer c
    ON c.id = d.customer_id

WHERE
    CAST(c.id AS varchar) = :customerId
    AND kv.ts >= :fromTs
    AND kd.key IN (
        'steam_loss_kg_day',
        'cost_loss_day',
        'steam_saved_kg',
        'cost_saved',
        'cost_per_kg',
        'steam_pressure',
        'orifice_diameter'
    )

GROUP BY
    c.id,
    c.title

ORDER BY
    cost_impact DESC;
			""", nativeQuery = true)

			List<Object[]> getProfitLoss(

			        @Param("customerId")
			        String customerId,

			        @Param("fromTs")
			        Long fromTs

			);
}