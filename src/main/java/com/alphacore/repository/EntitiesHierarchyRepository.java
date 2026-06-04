package com.alphacore.repository;

import com.alphacore.model.EntitiesHierarchy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface EntitiesHierarchyRepository extends JpaRepository<EntitiesHierarchy, UUID> {

    // 🔥 Get all events by entityId
    List<EntitiesHierarchy> findByEntityId(String entityId);

    // 🔥 Get latest records by tenant
    List<EntitiesHierarchy> findByTenantIdOrderByTsDesc(String tenantId);

    // 🔥 Get by serviceId
    List<EntitiesHierarchy> findByServiceId(String serviceId);

    // 🔥 Get latest 50 records (dashboard fast load)
    List<EntitiesHierarchy> findTop50ByOrderByTsDesc();
}