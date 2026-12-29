package ro.tuc.listeners;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ro.tuc.entities.Device;
import ro.tuc.repositories.DeviceRepository;

@Component
@RequiredArgsConstructor
public class DeviceSyncListener {
    private final DeviceRepository deviceRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @RabbitListener(queues = "sync_queue_devices")
    public void handleDeviceEvent(String message) throws Exception {

        JsonNode node = objectMapper.readTree(message);
        String type = node.get("type").asText();

        Long deviceId = node.get("deviceId").asLong();

        switch (type) {

            case "DEVICE_CREATED", "DEVICE_UPDATED" -> {
                String deviceName = node.get("deviceName").asText();
                double maxConsumption = node.get("maxConsumption").asDouble();
                Long userId = node.get("userId").asLong();

                Device device = new Device(deviceId, deviceName, maxConsumption, userId);
                deviceRepository.save(device);

                System.out.println("✓ Device sync (" + type + "): " + deviceId);
            }

            case "DEVICE_DELETED" -> {
                deviceRepository.deleteById(deviceId);
                System.out.println("✓ Device deleted sync: " + deviceId);
            }
        }
    }
}
