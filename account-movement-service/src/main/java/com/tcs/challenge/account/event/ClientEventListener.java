package com.tcs.challenge.account.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(value = "app.rabbitmq.enabled", havingValue = "true", matchIfMissing = false)
public class ClientEventListener {

    @RabbitListener(queues = "client.queue")
    public void handleClientEvent(String message) {
        log.info("Received client event: {}", message);
    }

}
