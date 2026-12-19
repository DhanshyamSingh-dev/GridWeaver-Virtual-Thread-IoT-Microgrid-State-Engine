
package com.gridweaver.gridweaver.controller;

import com.gridweaver.gridweaver.model.IoTDevice;
import com.gridweaver.gridweaver.service.DeviceSimulatorService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceSimulatorService deviceSimulatorService;

    public DeviceController(DeviceSimulatorService deviceSimulatorService) {
        this.deviceSimulatorService = deviceSimulatorService;
    }

    // API 1: Simulate IoT Devices
    @GetMapping("/simulate")
    public Map<String, Object> simulateDevices(
            @RequestParam(defaultValue = "10") int count) {

        if (count < 1 || count > 10000) {
            throw new IllegalArgumentException(
                    "Device count must be between 1 and 10000");
        }

        List<IoTDevice> devices =
                deviceSimulatorService.simulateDevices(count);

        return Map.of(
                "message", "IoT Devices Simulated Successfully",
                "totalDevices", devices.size(),
                "devices", devices
        );
    }

    // API 2: Get Device Statistics
   
@GetMapping("/stats")
public Map<String, Object> getDeviceStats(
        @RequestParam(defaultValue = "10") int count) {

    if (count < 1 || count > 10000) {
        throw new IllegalArgumentException(
                "Device count must be between 1 and 10000");
    }

    List<IoTDevice> devices =
            deviceSimulatorService.simulateDevices(count);

    double averageBattery = devices.stream()
            .mapToDouble(IoTDevice::getBatteryLevel)
            .average()
            .orElse(0);

    double totalPower = devices.stream()
            .mapToDouble(IoTDevice::getPowerGeneration)
            .sum();

    long chargingDevices = devices.stream()
            .filter(device -> "CHARGING".equals(device.getStatus()))
            .count();

    long dischargingDevices = devices.stream()
            .filter(device -> "DISCHARGING".equals(device.getStatus()))
            .count();

    long idleDevices = devices.stream()
            .filter(device -> "IDLE".equals(device.getStatus()))
            .count();

    long faultDevices = devices.stream()
            .filter(device -> "FAULT".equals(device.getStatus()))
            .count();

    return Map.of(
            "totalDevices", devices.size(),
            "averageBatteryLevel", averageBattery,
            "totalPowerGeneration", totalPower,
            "chargingDevices", chargingDevices,
            "dischargingDevices", dischargingDevices,
            "idleDevices", idleDevices,
            "faultDevices", faultDevices
    );
}

}
