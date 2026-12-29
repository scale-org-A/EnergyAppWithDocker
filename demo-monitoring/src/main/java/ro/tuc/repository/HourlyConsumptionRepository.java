package ro.tuc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.tuc.entities.HourlyConsumption;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface HourlyConsumptionRepository extends JpaRepository<HourlyConsumption, Long> {
    Optional<HourlyConsumption> findByDeviceIdAndHourStart(String deviceId, Instant hourStart);
    List<HourlyConsumption> findAllByDeviceIdAndHourStartBetween(String deviceId, Instant from, Instant to);
}
