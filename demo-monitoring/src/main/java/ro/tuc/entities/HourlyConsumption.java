package ro.tuc.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name="hourly_consumption",
        uniqueConstraints=@UniqueConstraint(columnNames = {"device_id","hour_start"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HourlyConsumption {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="device_id")
    private String deviceId;
    @Column(name="hour_start")
    private Instant hourStart;
    @Column(name="total_kwh")
    private BigDecimal totalKwh;
}

