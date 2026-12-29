package com.example.demo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
public class RabbitConfig {
    @Bean
    public TopicExchange syncExchange() {
        return new TopicExchange("sync_exchange");
    }

    @Bean
    public Queue userEventsQueue() {
        return new Queue("credentials_user_sync_queue", true);
    }

    @Bean
    public Binding bindingUserDeleted(Queue userEventsQueue, TopicExchange syncExchange) {
        return BindingBuilder
                .bind(userEventsQueue)
                .to(syncExchange)
                .with("user.#");
    }
}
