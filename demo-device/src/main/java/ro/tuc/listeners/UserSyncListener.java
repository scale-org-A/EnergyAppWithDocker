package ro.tuc.listeners;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ro.tuc.entities.UserMirror;
import ro.tuc.repositories.UserMirrorRepository;
import ro.tuc.services.DeviceService;

@Component
@RequiredArgsConstructor
public class UserSyncListener {

    private final UserMirrorRepository userMirrorRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final DeviceService deviceService;

    @RabbitListener(queues = "sync_queue_users")
    public void handleUserEvent(String message) throws Exception {

        JsonNode node = objectMapper.readTree(message);
        String type = node.get("type").asText();

        Long userId = node.get("userId").asLong();

        switch (type) {

            case "USER_CREATED" -> {
                String username = node.get("username").asText();
                userMirrorRepository.save(new UserMirror(userId, username));
                System.out.println("User created sync: " + userId);
            }

            case "USER_UPDATED" -> {
                String username = node.get("username").asText();
                userMirrorRepository.save(new UserMirror(userId, username));
                System.out.println("User updated sync: " + userId);
            }

            case "USER_DELETED" -> {
                userMirrorRepository.deleteById(userId);
                System.out.println("User deleted sync: " + userId);

                deviceService.getDevicesByUserId(userId).forEach(device -> {
                    deviceService.unassignDevice(device.getId());
                    System.out.println("Unassigned device " + device.getId() + " from deleted user " + userId);
                });
            }
        }
    }
}
