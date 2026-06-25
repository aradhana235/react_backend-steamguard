package com.alphacore.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.alphacore.model.Device;

@org.springframework.stereotype.Repository
public interface SteamTrapRepository
        extends JpaRepository<Device, UUID> {

    @Query(value = """

    SELECT

CAST(d.id AS varchar) AS deviceId,

CAST(c.id AS varchar) AS customerId,

c.title AS customerName,

d.name AS deviceName,


MAX(

CASE

WHEN kd.key='Temp_Channel1'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS inletTemp,


MAX(

CASE

WHEN kd.key='Temp_Channel2'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS outletTemp,


MAX(

CASE

WHEN kd.key='steam_saved_kg'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS steamSavedKg,


MAX(

CASE

WHEN kd.key='steam_loss_kg_day'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS steamLossKgDay,


MAX(

CASE

WHEN kd.key='cost_saved'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS costSaved,


MAX(

CASE

WHEN kd.key='cost_loss'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS costLoss,


MAX(

CASE

WHEN kd.key='cost_loss_day'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS costLossDay,


MAX(

CASE

WHEN kd.key='cost_loss_90days'

THEN COALESCE(t.dbl_v,t.long_v)

END

) AS costLoss90days,


MAX(

CASE

WHEN kd.key='trap_status'

THEN t.str_v

END

) AS trapStatus,


MAX(

to_timestamp(t.ts/1000)

) AS lastUpdate

FROM ts_kv_latest t

JOIN key_dictionary kd

ON kd.key_id=t.key

JOIN device d

ON d.id=t.entity_id

JOIN customer c

ON c.id=d.customer_id

WHERE

kd.key IN (

'Temp_Channel1',

'Temp_Channel2',

'steam_saved_kg',

'steam_loss_kg_day',

'cost_saved',

'cost_loss',

'cost_loss_day',

'cost_loss_90days',

'trap_status'

)

GROUP BY

d.id,

c.id,

c.title,

d.name

ORDER BY

c.title,

d.name;

    """, nativeQuery = true)

    List<Object[]> getSteamTrapData();

}