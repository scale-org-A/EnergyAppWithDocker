package ro.tuc.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ro.tuc.entities.DeviceMirror;
import ro.tuc.repository.DeviceMirrorRepository;

@Component
@RequiredArgsConstructor
public class DeviceSyncListener {

    private final DeviceMirrorRepository deviceMirrorRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @RabbitListener(queues = "sync_queue_monitoring_devices")
    public void onDeviceSync(String msg) throws Exception {
        JsonNode node = objectMapper.readTree(msg);

        if (!node.get("type").asText().equals("DEVICE_CREATED"))
            return;

        Long deviceId = node.get("deviceId").asLong();
        Long userId = node.get("userId").asLong();
        Double max = node.get("maxConsumption").asDouble();

        DeviceMirror mirror = new DeviceMirror(deviceId, userId, max);
        deviceMirrorRepository.save(mirror);

        System.out.println("Synced DEVICE " + deviceId);
    }

}
