package com.example.demo.listeners;

import com.example.demo.repositories.CredentialsRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserSyncListener {
    private final CredentialsRepository credentialsRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @RabbitListener(queues = "credentials_user_sync_queue")
    public void handleUserEvent(String message) throws JsonProcessingException {

        Map<String, Object> event = objectMapper.readValue(
                message,
                new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {}
        );
        String type = (String) event.get("type");

        switch (type) {
            case "USER_DELETED":
                handleUserDeleted(event);
                break;

            case "USER_UPDATED":
                handleUserUpdated(event);
                break;
        }
    }

    private void handleUserDeleted(Map<String, Object> event) {
        String username = (String) event.get("username");
        System.out.println("Received delete event for username: " + username);
        credentialsRepository.findByUsername(username).ifPresent(credentialsRepository::delete);
        System.out.println("Deleted credentials for username: " + username);
    }

    private void handleUserUpdated(Map<String, Object> event) {
        String oldUsername = (String) event.get("username");
        String newUsername = (String) event.get("newUsername");
        System.out.println("Received update event: oldUsername=" + oldUsername + ", newUsername=" + newUsername);

        credentialsRepository.findByUsername(oldUsername).ifPresent(cred -> {
            cred.setUsername(newUsername);
            credentialsRepository.save(cred);
            System.out.println("Updated credentials username from " + oldUsername + " to " + newUsername);
        });
    }
}
