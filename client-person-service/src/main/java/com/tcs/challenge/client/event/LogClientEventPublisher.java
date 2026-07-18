package com.tcs.challenge.client.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(value = "app.rabbitmq.enabled", havingValue = "false", matchIfMissing = true)
public class LogClientEventPublisher implements ClientEventPublisher {

    @Override
    public void publish(ClientEventDTO event) {
        log.debug("Client event logged: {} for clientId: {}", event.getEventType(), event.getClientId());
    }

}
