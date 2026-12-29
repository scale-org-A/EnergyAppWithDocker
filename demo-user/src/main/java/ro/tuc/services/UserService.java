package ro.tuc.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import ro.tuc.dtos.UserRequestDTO;
import ro.tuc.dtos.UserResponseDTO;
import ro.tuc.dtos.UserUpdateDTO;
import ro.tuc.entities.User;
import ro.tuc.mapper.UserMapper;
import ro.tuc.repositories.UserRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RabbitTemplate rabbitTemplate;
    private final WebClient userServiceWebClient;

    public UserResponseDTO createUser(UserRequestDTO requestDTO) throws JsonProcessingException {
        if (userRepository.findByUsername(requestDTO.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username-ul este deja folosit.");
        }
        User user = userMapper.toEntity(requestDTO);
        User savedUser = userRepository.save(user);

        Map<String, Object> event = Map.of(
                "type", "USER_CREATED",
                "userId", savedUser.getId(),
                "username", savedUser.getUsername()
        );

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "user.created",
                new ObjectMapper().writeValueAsString(event)
        );

        return userMapper.toResponseDTO(savedUser);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAllUsers1() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public UserResponseDTO updateUser(UserUpdateDTO updateDTO) throws JsonProcessingException {
        User existingUser = userRepository.findById(updateDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException("Utilizatorul cu ID " + updateDTO.getId() + " nu a fost gasit pentru actualizare."));

        String oldUsername = existingUser.getUsername();

        User updatedUser = userMapper.applyUpdate(existingUser, updateDTO);
        User savedUser = userRepository.save(updatedUser);

        Map<String, Object> event = Map.of(
                "type", "USER_UPDATED",
                "userId", savedUser.getId(),
                "username", oldUsername,
                "newUsername", savedUser.getUsername()
        );

        System.out.println("Sending USER_UPDATED event: oldUsername=" + oldUsername + ", newUsername=" + savedUser.getUsername());

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "user.updated",
                new ObjectMapper().writeValueAsString(event)
        );

        return userMapper.toResponseDTO(savedUser);
    }


    @Transactional
    public void deleteUser(Long id) throws JsonProcessingException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        System.out.println("Preparing to delete user: " + user.getUsername());

        Map<String, Object> event = Map.of(
                "type", "USER_DELETED",
                "userId", id,
                "username", user.getUsername()
        );

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "user.deleted",
                new ObjectMapper().writeValueAsString(event)
        );

        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAllUsersByRoleId(Long roleId) {
        return userRepository.findAllByRoleId(roleId).stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAllUsers() {
        List<User> users = userRepository.findAll();
        List<String> usernames = users.stream()
                .map(User::getUsername)
                .collect(Collectors.toList());

        Map<String, Long> usernameToCredentialId = userServiceWebClient.post()
                .uri("/get-ids")
                .bodyValue(usernames)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Long>>() {})
                .block();

        return users.stream()
                .map(user -> {
                    UserResponseDTO dto = userMapper.toResponseDTO(user);
                    dto.setCredentialId(usernameToCredentialId.get(user.getUsername()));
                    return dto;
                })
                .collect(Collectors.toList());
    }


//    @Transactional(readOnly = true)
//    public UserResponseDTO findUserById(Long id) {
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Utilizatorul cu ID " + id + " nu a fost gasit."));
//        return userMapper.toResponseDTO(user);
//    }
    @Transactional(readOnly = true)
    public UserResponseDTO findUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilizatorul cu ID " + id + " nu a fost gasit."));

        Map<String, Long> usernameToCredentialId = userServiceWebClient.post()
                .uri("/get-ids")
                .bodyValue(List.of(user.getUsername()))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Long>>() {})
                .block();

        UserResponseDTO dto = userMapper.toResponseDTO(user);
        dto.setCredentialId(usernameToCredentialId.get(user.getUsername()));

        return dto;
    }

}
