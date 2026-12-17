
package com.gridweaver.gridweaver.service;

import com.gridweaver.gridweaver.model.IoTDevice;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class DeviceSimulatorService {

    public List<IoTDevice> simulateDevices(int count) {

        // Start execution timer
        long startTime = System.currentTimeMillis();

        List<IoTDevice> devices = new ArrayList<>();

        // Create Virtual Thread Executor
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<IoTDevice>> tasks = new ArrayList<>();

            // Generate IoT device tasks
            for (int i = 1; i <= count; i++) {

                int deviceNumber = i;

                Future<IoTDevice> task = executor.submit(() -> {

                    return new IoTDevice(
                            "GW-" + deviceNumber,
                            "Solar Device " + deviceNumber,
                            "Zone A",
                            Math.random() * 100,
                            Math.random() * 10,
                            "ACTIVE"
                    );
                });

                tasks.add(task);
            }

            // Collect device results
            for (Future<IoTDevice> task : tasks) {

                devices.add(task.get());
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Device simulation failed", e);
        }

        // Calculate execution time
        long endTime = System.currentTimeMillis();

        long executionTime = endTime - startTime;

        // Print performance details
        System.out.println("========== GRIDWEAVER PERFORMANCE ==========");

        System.out.println(
                "Total Devices: " + devices.size());

        System.out.println(
                "Execution Time: " + executionTime + " ms");

        System.out.println(
                "Virtual Thread Simulation: Completed");

        System.out.println("============================================");

        return devices;
    }
}
