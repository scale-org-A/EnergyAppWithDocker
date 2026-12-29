package ro.tuc.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.tuc.entities.HourlyConsumption;
import ro.tuc.entities.Monitoring;
import ro.tuc.repository.HourlyConsumptionRepository;
import ro.tuc.repository.MonitoringRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class MonitoringService {
    private final MonitoringRepository monitoringRepository;
    private final HourlyConsumptionRepository hourlyRepository;

    @Transactional
    public void processMeasurement(String deviceId, Instant timestamp, BigDecimal value) {
        Monitoring monitoring = new Monitoring();
        monitoring.setDeviceId(deviceId);
        monitoring.setTimestamp(timestamp);
        monitoring.setValueKwh(value);
        monitoringRepository.save(monitoring);

        Instant hourStart = timestamp.truncatedTo(ChronoUnit.HOURS);
        HourlyConsumption hourly = hourlyRepository.findByDeviceIdAndHourStart(deviceId, hourStart)
                .orElseGet(() -> {
                    HourlyConsumption h = new HourlyConsumption();
                    h.setDeviceId(deviceId);
                    h.setHourStart(hourStart);
                    h.setTotalKwh(BigDecimal.ZERO);
                    return h;
                });
        hourly.setTotalKwh(hourly.getTotalKwh().add(value));
        hourlyRepository.save(hourly);
    }
}

