package ro.tuc.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableRabbit
public class RabbitConfig {

    @Bean
    public TopicExchange dataExchange() {
        return new TopicExchange("data_exchange", true, false);
    }

    @Bean
    public TopicExchange syncExchange() {
        return new TopicExchange("sync_exchange", true, false);
    }

    @Bean
    public Queue syncQueueMonitoringDevices() {
        return new Queue("sync_queue_monitoring_devices", true);
    }

    @Bean
    public Binding bindDeviceSyncMonitoring() {
        return BindingBuilder
                .bind(syncQueueMonitoringDevices())
                .to(syncExchange())
                .with("device.#");
    }

    //datele din coada puse de simulator
    @Bean
    public Queue dataQueueMonitoring() {
        return new Queue("data_queue_monitoring", true);
    }

    @Bean
    public Binding bindDataQueueMonitoring() {
        return BindingBuilder
                .bind(dataQueueMonitoring())
                .to(dataExchange())
                .with("measurement.#");
    }
}