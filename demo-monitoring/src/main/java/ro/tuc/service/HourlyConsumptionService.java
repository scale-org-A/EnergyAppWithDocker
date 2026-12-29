package ro.tuc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.tuc.entities.HourlyConsumption;
import ro.tuc.repository.HourlyConsumptionRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HourlyConsumptionService {
    private final HourlyConsumptionRepository hourlyRepository;

    public List<HourlyConsumption> getHourlyConsumption(String deviceId, Instant from, Instant to) {
        return hourlyRepository.findAllByDeviceIdAndHourStartBetween(deviceId, from, to);
    }

}
