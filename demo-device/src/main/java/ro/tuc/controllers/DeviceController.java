package ro.tuc.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import ro.tuc.dtos.DeviceDTO;
import ro.tuc.entities.UserDeviceDetails;
import ro.tuc.services.DeviceService;

import java.util.List;
import java.util.Objects;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping(value = "/api/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @PostMapping
    public ResponseEntity<DeviceDTO> createDevice(@RequestBody DeviceDTO dto) throws JsonProcessingException {
        return ResponseEntity.ok(deviceService.createDevice(dto));
    }

    @GetMapping
    public ResponseEntity<List<DeviceDTO>> getAllDevices() {
        return ResponseEntity.ok(deviceService.getAllDevices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeviceDTO> getDeviceById(@PathVariable Long id) {
        return ResponseEntity.ok(deviceService.getDeviceById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeviceDTO> updateDevice(@PathVariable Long id, @RequestBody DeviceDTO dto) {
        return ResponseEntity.ok(deviceService.updateDevice(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long id) {
        deviceService.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DeviceDTO>> getDevicesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(deviceService.getDevicesByUserId(userId));
    }

    @PostMapping("/{deviceId}/assign/{userId}")
    public ResponseEntity<DeviceDTO> assignDevice(@PathVariable Long deviceId, @PathVariable Long userId) {
        return ResponseEntity.ok(deviceService.assignDeviceToUser(deviceId, userId));
    }

    @PostMapping("/{deviceId}/unassign/{userId}")
    public ResponseEntity<DeviceDTO> unassignDevice(@PathVariable Long deviceId) {
        return ResponseEntity.ok(deviceService.unassignDevice(deviceId));
    }

    @GetMapping("/my")
    public ResponseEntity<List<DeviceDTO>> getMyDevices() {
        UserDeviceDetails user = (UserDeviceDetails)
                Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        assert user != null;
        Long userId = user.getUserId();
        System.out.println(userId);
        return ResponseEntity.ok(deviceService.getDevicesByUserId(userId));
    }
}
