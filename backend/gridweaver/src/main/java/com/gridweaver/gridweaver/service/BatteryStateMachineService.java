
package com.gridweaver.gridweaver.service;

import com.gridweaver.gridweaver.model.BatteryEvent;
import com.gridweaver.gridweaver.model.BatteryState;

import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.statemachine.StateMachine;
import org.springframework.stereotype.Service;

@Service
public class BatteryStateMachineService {

    private final StateMachine<BatteryState, BatteryEvent> stateMachine;

    public BatteryStateMachineService(
            StateMachine<BatteryState, BatteryEvent> stateMachine) {
        this.stateMachine = stateMachine;
    }

    public BatteryState processEvent(BatteryEvent event) {

        stateMachine.startReactively().block();

        Message<BatteryEvent> message = MessageBuilder
                .withPayload(event)
                .build();

        stateMachine.sendEvent(
                reactor.core.publisher.Mono.just(message)
        ).blockLast();

        return stateMachine.getState().getId();
    }
}
