package com.alphacore.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "rule_node_debug_event")
public class EntitiesHierarchy {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "tenant_id")
    private String tenantId;

    @Column(name = "ts")
    private Long ts;

    @Column(name = "entity_id")
    private String entityId;

    @Column(name = "service_id")
    private String serviceId;

    @Column(name = "e_type")
    private String eType;

    @Column(name = "e_entity_id")
    private String eEntityId;

    @Column(name = "e_entity_type")
    private String eEntityType;

    @Column(name = "e_data_type")
    private String eDataType;

    @Column(name = "e_relation_type")
    private String eRelationType;

    @Column(name = "e_data", columnDefinition = "TEXT")
    private String eData;

    @Column(name = "e_metadata", columnDefinition = "TEXT")
    private String eMetadata;

    @Column(name = "e_error", columnDefinition = "TEXT")
    private String eError;

    // ================= GETTERS & SETTERS =================

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getTs() {
        return ts;
    }

    public void setTs(Long ts) {
        this.ts = ts;
    }

    public String getEntityId() {
        return entityId;
    }

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getEType() {
        return eType;
    }

    public void setEType(String eType) {
        this.eType = eType;
    }

    public String getEEntityId() {
        return eEntityId;
    }

    public void setEEntityId(String eEntityId) {
        this.eEntityId = eEntityId;
    }

    public String getEEntityType() {
        return eEntityType;
    }

    public void setEEntityType(String eEntityType) {
        this.eEntityType = eEntityType;
    }

    public String getEDataType() {
        return eDataType;
    }

    public void setEDataType(String eDataType) {
        this.eDataType = eDataType;
    }

    public String getERelationType() {
        return eRelationType;
    }

    public void setERelationType(String eRelationType) {
        this.eRelationType = eRelationType;
    }

    public String getEData() {
        return eData;
    }

    public void setEData(String eData) {
        this.eData = eData;
    }

    public String getEMetadata() {
        return eMetadata;
    }

    public void setEMetadata(String eMetadata) {
        this.eMetadata = eMetadata;
    }

    public String getEError() {
        return eError;
    }

    public void setEError(String eError) {
        this.eError = eError;
    }
}