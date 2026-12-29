package ro.tuc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.tuc.entities.Monitoring;

@Repository
public interface MonitoringRepository extends JpaRepository<Monitoring, Long> {
}
