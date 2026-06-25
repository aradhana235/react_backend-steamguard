package com.alphacore.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class CountRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getCustomerSummary() {

        String sql = """
        
SELECT

c.title AS customer_name,

COUNT(*) AS total_devices,

COUNT(
  CASE
    WHEN LOWER(kv.str_v) = 'normal'
    THEN 1
  END
) AS normal_count,

COUNT(
  CASE
    WHEN LOWER(kv.str_v) = 'blocked'
    THEN 1
  END
) AS blocked_count,

COUNT(
  CASE
    WHEN LOWER(kv.str_v) = 'partial leak'
    THEN 1
  END
) AS partial_leak_count,

COUNT(
  CASE
    WHEN LOWER(kv.str_v) = 'full leak'
    THEN 1
  END
) AS full_leak_count

FROM ts_kv_latest kv

JOIN key_dictionary kd
ON kd.key_id = kv.key

JOIN device d
ON d.id = kv.entity_id

JOIN customer c
ON c.id = d.customer_id

WHERE kd.key = 'trap_status'

GROUP BY c.title

ORDER BY c.title;        """;

        return jdbcTemplate.queryForList(sql);
    }
}