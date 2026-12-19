
package com.gridweaver.gridweaver.model;

public class IoTDevice {

    private String deviceId;
    private String deviceName;
    private String location;
    private double batteryLevel;
    private double powerGeneration;
    private String status;

    // Connected Battery
    private Battery battery;

    public IoTDevice() {
    }

    public IoTDevice(String deviceId, String deviceName,
                     String location, double batteryLevel,
                     double powerGeneration, String status) {

        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.location = location;
        this.batteryLevel = batteryLevel;
        this.powerGeneration = powerGeneration;
        this.status = status;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public double getPowerGeneration() {
        return powerGeneration;
    }

    public void setPowerGeneration(double powerGeneration) {
        this.powerGeneration = powerGeneration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Battery getBattery() {
        return battery;
    }

    public void setBattery(Battery battery) {
        this.battery = battery;
    }
}
