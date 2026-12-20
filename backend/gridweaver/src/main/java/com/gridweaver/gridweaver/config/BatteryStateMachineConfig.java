
package com.gridweaver.gridweaver.config;

import com.gridweaver.gridweaver.model.BatteryEvent;
import com.gridweaver.gridweaver.model.BatteryState;

import org.springframework.context.annotation.Configuration;
import org.springframework.statemachine.config.EnableStateMachine;
import org.springframework.statemachine.config.EnumStateMachineConfigurerAdapter;
import org.springframework.statemachine.config.builders.StateMachineStateConfigurer;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;

import java.util.EnumSet;

@Configuration
@EnableStateMachine
public class BatteryStateMachineConfig
        extends EnumStateMachineConfigurerAdapter<BatteryState, BatteryEvent> {

    @Override
    public void configure(
            StateMachineStateConfigurer<BatteryState, BatteryEvent> states)
            throws Exception {

        states
            .withStates()
            .initial(BatteryState.IDLE)
            .states(EnumSet.allOf(BatteryState.class));
    }

    @Override
    public void configure(
            StateMachineTransitionConfigurer<BatteryState, BatteryEvent> transitions)
            throws Exception {

        transitions
            .withExternal()
                .source(BatteryState.IDLE)
                .target(BatteryState.CHARGING)
                .event(BatteryEvent.START_CHARGING)

            .and()
            .withExternal()
                .source(BatteryState.IDLE)
                .target(BatteryState.DISCHARGING)
                .event(BatteryEvent.START_DISCHARGING)

            .and()
            .withExternal()
                .source(BatteryState.CHARGING)
                .target(BatteryState.IDLE)
                .event(BatteryEvent.STOP_OPERATION)

            .and()
            .withExternal()
                .source(BatteryState.DISCHARGING)
                .target(BatteryState.IDLE)
                .event(BatteryEvent.STOP_OPERATION)

            .and()
            .withExternal()
                .source(BatteryState.CHARGING)
                .target(BatteryState.FAULT)
                .event(BatteryEvent.BATTERY_FAILURE)

            .and()
            .withExternal()
                .source(BatteryState.DISCHARGING)
                .target(BatteryState.FAULT)
                .event(BatteryEvent.BATTERY_FAILURE)

            .and()
            .withExternal()
                .source(BatteryState.FAULT)
                .target(BatteryState.IDLE)
                .event(BatteryEvent.RESET_BATTERY);
    }
}
