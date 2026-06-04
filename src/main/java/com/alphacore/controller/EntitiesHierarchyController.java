package com.alphacore.controller;

import com.alphacore.model.EntitiesHierarchy;
import com.alphacore.repository.EntitiesHierarchyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/entities")
@CrossOrigin("*")
public class EntitiesHierarchyController {

    @Autowired
    private EntitiesHierarchyRepository repository;

    // 🔥 Get all entities (dashboard sidebar)
    @GetMapping("/all")
    public List<EntitiesHierarchy> getAllEntities() {
        return repository.findTop50ByOrderByTsDesc();
    }

    // 🔥 Get entity by ID
    @GetMapping("/{id}")
    public EntitiesHierarchy getById(@PathVariable UUID id) {
        return repository.findById(id).orElse(null);
    }

    // 🔥 Get by entityId (device wise)
    @GetMapping("/entity/{entityId}")
    public List<EntitiesHierarchy> getByEntityId(@PathVariable String entityId) {
        return repository.findByEntityId(entityId);
    }

    // 🔥 Get by tenant (multi-tenant support)
    @GetMapping("/tenant/{tenantId}")
    public List<EntitiesHierarchy> getByTenant(@PathVariable String tenantId) {
        return repository.findByTenantIdOrderByTsDesc(tenantId);
    }

    // 🔥 Get by serviceId
    @GetMapping("/service/{serviceId}")
    public List<EntitiesHierarchy> getByService(@PathVariable String serviceId) {
        return repository.findByServiceId(serviceId);
    }
}