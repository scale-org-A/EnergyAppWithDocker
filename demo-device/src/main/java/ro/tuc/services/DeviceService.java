package ro.tuc.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import ro.tuc.dtos.DeviceDTO;

import java.util.List;

public interface DeviceService {
    DeviceDTO createDevice(DeviceDTO dto) throws JsonProcessingException;

    DeviceDTO updateDevice(Long id, DeviceDTO dto) throws JsonProcessingException;

    void deleteDevice(Long id) throws JsonProcessingException;

    List<DeviceDTO> getAllDevices();

    DeviceDTO getDeviceById(Long id);

    List<DeviceDTO> getDevicesByUserId(Long userId);

    DeviceDTO assignDeviceToUser(Long deviceId, Long userId);

    DeviceDTO unassignDevice(Long deviceId);
}
