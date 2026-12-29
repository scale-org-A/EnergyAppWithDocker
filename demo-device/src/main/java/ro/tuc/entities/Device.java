package ro.tuc.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "devices")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String deviceName;

    @Column(nullable = false)
    private Double maxConsumption;

    private Long userId;
}
