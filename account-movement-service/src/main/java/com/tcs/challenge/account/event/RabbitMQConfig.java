package com.tcs.challenge.account.event;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(value = "app.rabbitmq.enabled", havingValue = "true", matchIfMissing = false)
public class RabbitMQConfig {

    public static final String EXCHANGE = "client.exchange";
    public static final String QUEUE = "client.queue";
    public static final String ROUTING_KEY = "client.*";

    @Bean
    public TopicExchange clientExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue clientQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public Binding clientBinding(Queue clientQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(clientQueue).to(clientExchange).with(ROUTING_KEY);
    }

}
