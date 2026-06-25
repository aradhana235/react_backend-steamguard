package com.alphacore.dto;

public class ProfitLossDto {

    private String customerName;

    private String trapName;

    private String trapStatus;

    private Long steamLoss;

    private Long costImpact;

    private Long steamSaved;

    private Long costSaved;

    private Long variableCost;

    private Long costPerKg;

    private Long diameter;

    private Long pressure;


    public ProfitLossDto() {
    }


    public ProfitLossDto(
            String customerName,
            String trapName,
            String trapStatus,
            Long steamLoss,
            Long costImpact,
            Long steamSaved,
            Long costSaved,
            Long variableCost,
            Long costPerKg,
            Long diameter,
            Long pressure) {

        this.customerName = customerName;
        this.trapName = trapName;
        this.trapStatus = trapStatus;
        this.steamLoss = steamLoss;
        this.costImpact = costImpact;
        this.steamSaved = steamSaved;
        this.costSaved = costSaved;
        this.variableCost = variableCost;
        this.costPerKg = costPerKg;
        this.diameter = diameter;
        this.pressure = pressure;
    }


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getTrapName() {
        return trapName;
    }

    public void setTrapName(String trapName) {
        this.trapName = trapName;
    }

    public String getTrapStatus() {
        return trapStatus;
    }

    public void setTrapStatus(String trapStatus) {
        this.trapStatus = trapStatus;
    }

    public Long getSteamLoss() {
        return steamLoss;
    }

    public void setSteamLoss(Long steamLoss) {
        this.steamLoss = steamLoss;
    }

    public Long getCostImpact() {
        return costImpact;
    }

    public void setCostImpact(Long costImpact) {
        this.costImpact = costImpact;
    }

    public Long getSteamSaved() {
        return steamSaved;
    }

    public void setSteamSaved(Long steamSaved) {
        this.steamSaved = steamSaved;
    }

    public Long getCostSaved() {
        return costSaved;
    }

    public void setCostSaved(Long costSaved) {
        this.costSaved = costSaved;
    }

    public Long getVariableCost() {
        return variableCost;
    }

    public void setVariableCost(Long variableCost) {
        this.variableCost = variableCost;
    }

    public Long getCostPerKg() {
        return costPerKg;
    }

    public void setCostPerKg(Long costPerKg) {
        this.costPerKg = costPerKg;
    }

    public Long getDiameter() {
        return diameter;
    }

    public void setDiameter(Long diameter) {
        this.diameter = diameter;
    }

    public Long getPressure() {
        return pressure;
    }

    public void setPressure(Long pressure) {
        this.pressure = pressure;
    }

}