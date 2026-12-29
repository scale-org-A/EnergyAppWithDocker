package ro.tuc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.tuc.entities.HourlyConsumption;
import ro.tuc.repository.HourlyConsumptionRepository;
import ro.tuc.service.HourlyConsumptionService;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/monitoring")
@RequiredArgsConstructor
public class MonitoringController {

    private final HourlyConsumptionService hourlyService;

    @GetMapping("/consumption/day")
    public List<Map<String, Object>> getDay(@RequestParam String deviceId, @RequestParam String date) {

        LocalDate d = LocalDate.parse(date);
        Instant start = d.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant end = d.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        List<HourlyConsumption> rows = hourlyService.getHourlyConsumption(deviceId, start, end);

        return rows.stream()
                .map(r -> {
                    Map<String, Object> m = new HashMap<>();
                    m.put("hour", r.getHourStart().atZone(ZoneOffset.UTC).getHour());
                    m.put("value", r.getTotalKwh());
                    return m;
                })
                .collect(Collectors.toList());
    }
}

