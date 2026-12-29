package ro.tuc.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name="monitorings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Monitoring {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String deviceId;
    private Instant timestamp;
    private BigDecimal valueKwh;
}
