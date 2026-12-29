package ro.tuc.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ro.tuc.dtos.DeviceDTO;
import ro.tuc.entities.Device;
import ro.tuc.handlers.UserNotFoundException;
import ro.tuc.repositories.DeviceRepository;
import ro.tuc.repositories.UserMirrorRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeviceServiceImplementation implements DeviceService {

    private final DeviceRepository deviceRepository;
    private final UserMirrorRepository userMirrorRepository;
    private final RabbitTemplate rabbitTemplate;

    private DeviceDTO mapToDTO(Device device) {
        return DeviceDTO.builder()
                .id(device.getId())
                .deviceName(device.getDeviceName())
                .maxConsumption(device.getMaxConsumption())
                .userId(device.getUserId())
                .build();
    }

    private Device mapToEntity(DeviceDTO dto) {
        return Device.builder()
                .id(dto.getId())
                .deviceName(dto.getDeviceName())
                .maxConsumption(dto.getMaxConsumption())
                .userId(dto.getUserId())
                .build();
    }

    @Override
    public DeviceDTO createDevice(DeviceDTO dto) throws JsonProcessingException {
        if (!userMirrorRepository.existsById(dto.getUserId())) {
            throw new UserNotFoundException(dto.getUserId());
        }
        Device device = mapToEntity(dto);
        Device saved = deviceRepository.save(device);

        Map<String, Object> event = Map.of(
                "type", "DEVICE_CREATED",
                "deviceId", saved.getId(),
                "deviceName", saved.getDeviceName(),
                "userId", saved.getUserId(),
                "maxConsumption", saved.getMaxConsumption()
        );

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "device.created",
                new ObjectMapper().writeValueAsString(event)
        );
        return mapToDTO(saved);
    }

    @Override
    public DeviceDTO updateDevice(Long id, DeviceDTO dto) throws JsonProcessingException {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id " + id));
        device.setDeviceName(dto.getDeviceName());
        device.setMaxConsumption(dto.getMaxConsumption());
        device.setUserId(dto.getUserId());

        Device updated = deviceRepository.save(device);

        Map<String, Object> event = Map.of(
                "type", "DEVICE_UPDATED",
                "deviceId", updated.getId(),
                "deviceName", updated.getDeviceName(),
                "userId", updated.getUserId(),
                "maxConsumption", updated.getMaxConsumption()
        );

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "device.updated",
                new ObjectMapper().writeValueAsString(event)
        );
        return mapToDTO(updated);
    }

    @Override
    public void deleteDevice(Long id) throws JsonProcessingException {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id " + id));

        Map<String, Object> event = Map.of(
                "type", "DEVICE_DELETED",
                "deviceId", device.getId(),
                "userId", device.getUserId()
        );

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "device.deleted",
                new ObjectMapper().writeValueAsString(event)
        );

        deviceRepository.deleteById(id);
    }

    @Override
    public List<DeviceDTO> getAllDevices() {
        return deviceRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DeviceDTO getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Device not found with id " + id));
    }

    @Override
    public List<DeviceDTO> getDevicesByUserId(Long userId) {
        return deviceRepository.findByUserId(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DeviceDTO assignDeviceToUser(Long deviceId, Long userId) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found"));
        device.setUserId(userId);
        return mapToDTO(deviceRepository.save(device));
    }

    @Override
    public DeviceDTO unassignDevice(Long deviceId) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found"));
        device.setUserId(null);
        return mapToDTO(deviceRepository.save(device));
    }
}
