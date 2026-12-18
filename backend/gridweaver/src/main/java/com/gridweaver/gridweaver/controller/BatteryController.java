
package com.gridweaver.gridweaver.controller;

import com.gridweaver.gridweaver.model.Battery;
import com.gridweaver.gridweaver.model.BatteryState;
import com.gridweaver.gridweaver.service.BatteryStateService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/battery")
public class BatteryController {

    private final BatteryStateService batteryStateService;

    public BatteryController(BatteryStateService batteryStateService) {
        this.batteryStateService = batteryStateService;
    }

    @GetMapping("/evaluate")
    public Battery evaluateBattery(

            @RequestParam(defaultValue = "BAT-001") String batteryId,
            @RequestParam(defaultValue = "75") double chargeLevel,
            @RequestParam(defaultValue = "48") double voltage,
            @RequestParam(defaultValue = "90") double gridLoad) {

        Battery battery = new Battery(
                batteryId,
                chargeLevel,
                voltage,
                BatteryState.IDLE
        );

        return batteryStateService.updateBatteryState(
                battery, gridLoad
        );
    }
}
