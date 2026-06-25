//package com.alphacore.dto;
//
//public class SteamTrapDTO {
//
//}



package com.alphacore.dto;

import java.sql.Timestamp;

public class SteamTrapDTO {

    private String customerName;

    private String deviceName;

    private Double inletTemp;

    private Double outletTemp;

    private Double steamSavedKg;

    private Double steamLossKgDay;

    private Double costSaved;

    private Double costLoss;

    private Double costLossDay;

    private Double costLoss90days;

    private String trapStatus;

    private Timestamp lastUpdate;


    public SteamTrapDTO() {
    }


    public SteamTrapDTO(
            String customerName,
            String deviceName,
            Double inletTemp,
            Double outletTemp,
            Double steamSavedKg,
            Double steamLossKgDay,
            Double costSaved,
            Double costLoss,
            Double costLossDay,
            Double costLoss90days,
            String trapStatus,
            Timestamp lastUpdate) {

        this.customerName = customerName;
        this.deviceName = deviceName;
        this.inletTemp = inletTemp;
        this.outletTemp = outletTemp;
        this.steamSavedKg = steamSavedKg;
        this.steamLossKgDay = steamLossKgDay;
        this.costSaved = costSaved;
        this.costLoss = costLoss;
        this.costLossDay = costLossDay;
        this.costLoss90days = costLoss90days;
        this.trapStatus = trapStatus;
        this.lastUpdate = lastUpdate;
    }


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public Double getInletTemp() {
        return inletTemp;
    }

    public void setInletTemp(Double inletTemp) {
        this.inletTemp = inletTemp;
    }

    public Double getOutletTemp() {
        return outletTemp;
    }

    public void setOutletTemp(Double outletTemp) {
        this.outletTemp = outletTemp;
    }

    public Double getSteamSavedKg() {
        return steamSavedKg;
    }

    public void setSteamSavedKg(Double steamSavedKg) {
        this.steamSavedKg = steamSavedKg;
    }

    public Double getSteamLossKgDay() {
        return steamLossKgDay;
    }

    public void setSteamLossKgDay(Double steamLossKgDay) {
        this.steamLossKgDay = steamLossKgDay;
    }

    public Double getCostSaved() {
        return costSaved;
    }

    public void setCostSaved(Double costSaved) {
        this.costSaved = costSaved;
    }

    public Double getCostLoss() {
        return costLoss;
    }

    public void setCostLoss(Double costLoss) {
        this.costLoss = costLoss;
    }

    public Double getCostLossDay() {
        return costLossDay;
    }

    public void setCostLossDay(Double costLossDay) {
        this.costLossDay = costLossDay;
    }

    public Double getCostLoss90days() {
        return costLoss90days;
    }

    public void setCostLoss90days(Double costLoss90days) {
        this.costLoss90days = costLoss90days;
    }

    public String getTrapStatus() {
        return trapStatus;
    }

    public void setTrapStatus(String trapStatus) {
        this.trapStatus = trapStatus;
    }

    public Timestamp getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Timestamp lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

}