
package com.gridweaver.gridweaver.controller;

import com.gridweaver.gridweaver.model.BatteryEvent;
import com.gridweaver.gridweaver.model.BatteryState;
import com.gridweaver.gridweaver.service.BatteryStateMachineService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/battery/state-machine")
public class BatteryStateMachineController {

    private final BatteryStateMachineService stateMachineService;

    public BatteryStateMachineController(
            BatteryStateMachineService stateMachineService) {
        this.stateMachineService = stateMachineService;
    }

    @GetMapping("/event")
    public BatteryState processEvent(
            @RequestParam BatteryEvent event) {

        return stateMachineService.processEvent(event);
    }
}
