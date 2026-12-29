package ro.tuc.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Message;
import com.rabbitmq.client.Channel;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ro.tuc.service.MonitoringService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class MeasureListener {
    private final MonitoringService monitoringService;
    private final ObjectMapper om = new ObjectMapper();

    @RabbitListener(queues = "data_queue_monitoring", ackMode = "MANUAL")
    public void receive(String payload, Channel channel, Message message) throws IOException {
        try {
            JsonNode node = om.readTree(payload);
            String deviceId = node.get("deviceId").asText();
            Instant ts = Instant.parse(node.get("timestamp").asText());
            BigDecimal value = new BigDecimal(node.get("value_kwh").asText());
            monitoringService.processMeasurement(deviceId, ts, value);
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        } catch (Exception ex) {
            channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, true);
        }
    }
}

