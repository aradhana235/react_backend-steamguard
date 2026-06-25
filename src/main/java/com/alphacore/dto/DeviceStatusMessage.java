package com.alphacore.dto;

public class DeviceStatusMessage {

    private Long deviceId;

    private String deviceName;

    private String status;

    public DeviceStatusMessage() {
    }

    public DeviceStatusMessage(
            Long deviceId,
            String deviceName,
            String status) {

        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.status = status;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}