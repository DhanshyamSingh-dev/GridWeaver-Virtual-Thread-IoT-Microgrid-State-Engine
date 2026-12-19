
package com.gridweaver.gridweaver.service;

import com.gridweaver.gridweaver.model.Battery;
import com.gridweaver.gridweaver.model.BatteryState;
import com.gridweaver.gridweaver.model.IoTDevice;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class DeviceSimulatorService {

    private final BatteryStateService batteryStateService;

    public DeviceSimulatorService(
            BatteryStateService batteryStateService) {
        this.batteryStateService = batteryStateService;
    }

    public List<IoTDevice> simulateDevices(int count) {

        long startTime = System.currentTimeMillis();

        List<IoTDevice> devices = new ArrayList<>();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<IoTDevice>> tasks = new ArrayList<>();

            for (int i = 1; i <= count; i++) {

                int deviceNumber = i;

                Future<IoTDevice> task = executor.submit(() -> {

                    double batteryLevel = Math.random() * 100;
                    double powerGeneration = Math.random() * 10;
                    double voltage = 40 + Math.random() * 10;
                    double gridLoad = Math.random() * 100;

                    Battery battery = new Battery(
                            "BAT-" + deviceNumber,
                            batteryLevel,
                            voltage,
                            BatteryState.IDLE
                    );

                    batteryStateService.updateBatteryState(
                            battery, gridLoad
                    );

                    IoTDevice device = new IoTDevice(
                            "GW-" + deviceNumber,
                            "Solar Device " + deviceNumber,
                            "Zone A",
                            batteryLevel,
                            powerGeneration,
                            battery.getState().name()
                    );

                    device.setBattery(battery);

                    return device;
                });

                tasks.add(task);
            }

            for (Future<IoTDevice> task : tasks) {
                devices.add(task.get());
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Device simulation failed", e);
        }

        long executionTime =
                System.currentTimeMillis() - startTime;

        System.out.println("========== GRIDWEAVER PERFORMANCE ==========");
        System.out.println("Total Devices: " + devices.size());
        System.out.println("Execution Time: " + executionTime + " ms");
        System.out.println("Virtual Thread Simulation: Completed");
        System.out.println("Battery State Integration: Completed");
        System.out.println("============================================");

        return devices;
    }
}
