
package com.gridweaver.gridweaver.service;

import com.gridweaver.gridweaver.model.Battery;
import com.gridweaver.gridweaver.model.BatteryState;

import org.springframework.stereotype.Service;

@Service
public class BatteryStateService {

    public Battery updateBatteryState(Battery battery,
                                      double gridLoad) {

        // Invalid battery values
        if (battery.getChargeLevel() < 0
                || battery.getChargeLevel() > 100
                || battery.getVoltage() <= 0
                || gridLoad < 0
                || gridLoad > 100) {

            battery.setState(BatteryState.FAULT);
            return battery;
        }

        // Low battery condition
        if (battery.getChargeLevel() <= 10) {

            battery.setState(BatteryState.CHARGING);
        }

        // High grid load condition
        else if (gridLoad > 80
                && battery.getChargeLevel() > 20) {

            battery.setState(BatteryState.DISCHARGING);
        }

        // Low grid load and battery needs charging
        else if (gridLoad < 30
                && battery.getChargeLevel() < 90) {

            battery.setState(BatteryState.CHARGING);
        }

        // Normal condition
        else {

            battery.setState(BatteryState.IDLE);
        }

        return battery;
    }
}
