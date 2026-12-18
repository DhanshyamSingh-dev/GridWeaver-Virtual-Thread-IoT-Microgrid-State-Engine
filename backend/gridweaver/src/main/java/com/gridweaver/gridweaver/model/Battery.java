
package com.gridweaver.gridweaver.model;

public class Battery {

    private String batteryId;
    private double chargeLevel;
    private double voltage;
    private BatteryState state;

    public Battery() {
    }

    public Battery(String batteryId, double chargeLevel,
                   double voltage, BatteryState state) {

        this.batteryId = batteryId;
        this.chargeLevel = chargeLevel;
        this.voltage = voltage;
        this.state = state;
    }

    public String getBatteryId() {
        return batteryId;
    }

    public void setBatteryId(String batteryId) {
        this.batteryId = batteryId;
    }

    public double getChargeLevel() {
        return chargeLevel;
    }

    public void setChargeLevel(double chargeLevel) {
        this.chargeLevel = chargeLevel;
    }

    public double getVoltage() {
        return voltage;
    }

    public void setVoltage(double voltage) {
        this.voltage = voltage;
    }

    public BatteryState getState() {
        return state;
    }

    public void setState(BatteryState state) {
        this.state = state;
    }
}
