package com.tcs.challenge.client.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(value = "app.rabbitmq.enabled", havingValue = "true", matchIfMissing = false)
public class RabbitMQClientEventPublisher implements ClientEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void publish(ClientEventDTO event) {
        String json = String.format(
                "{\"eventType\":\"%s\",\"clientId\":\"%s\",\"name\":\"%s\",\"identification\":\"%s\"}",
                event.getEventType(), event.getClientId(),
                event.getName(), event.getIdentification()
        );
        log.info("Publishing client event: {} for clientId: {}", event.getEventType(), event.getClientId());
        rabbitTemplate.convertAndSend("client.exchange", "client." + event.getEventType(), json);
    }

}
