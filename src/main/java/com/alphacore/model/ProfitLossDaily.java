package com.alphacore.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "profit_loss_daily")
public class ProfitLossDaily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @Column(name = "device_id", nullable = false)
    private UUID deviceId;

    @Column(name = "device_name")
    private String deviceName;

    @Column(name = "log_date", nullable = false)
    private LocalDate logDate;

    @Column(name = "steam_loss_kg")
    private Double steamLossKg = 0.0;

    @Column(name = "cost_impact")
    private Double costImpact = 0.0;

    @Column(name = "steam_saved_kg")
    private Double steamSavedKg = 0.0;

    @Column(name = "cost_saved")
    private Double costSaved = 0.0;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UUID getCustomerId() { return customerId; }
    public void setCustomerId(UUID customerId) { this.customerId = customerId; }

    public UUID getDeviceId() { return deviceId; }
    public void setDeviceId(UUID deviceId) { this.deviceId = deviceId; }

    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public Double getSteamLossKg() { return steamLossKg; }
    public void setSteamLossKg(Double steamLossKg) { this.steamLossKg = steamLossKg; }

    public Double getCostImpact() { return costImpact; }
    public void setCostImpact(Double costImpact) { this.costImpact = costImpact; }

    public Double getSteamSavedKg() { return steamSavedKg; }
    public void setSteamSavedKg(Double steamSavedKg) { this.steamSavedKg = steamSavedKg; }

    public Double getCostSaved() { return costSaved; }
    public void setCostSaved(Double costSaved) { this.costSaved = costSaved; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}