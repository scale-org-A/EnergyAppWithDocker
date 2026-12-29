package ro.tuc.config;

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
        return new TopicExchange("sync_exchange", true, false);
    }

    @Bean
    public Queue syncQueueUsers() {
        return new Queue("sync_queue_users", true);
    }

    @Bean
    public Binding bindSyncUsers() {
        return BindingBuilder
                .bind(syncQueueUsers())
                .to(syncExchange())
                .with("user.#");
    }

    @Bean
    public Queue syncQueueDevices() {
        return new Queue("sync_queue_devices", true);
    }

    @Bean
    public Binding bindSyncDevices() {
        return BindingBuilder
                .bind(syncQueueDevices())
                .to(syncExchange())
                .with("device.#");
    }

}
