package ro.tuc.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class DeviceDTO {
    private Long id;
    private String deviceName;
    private Double maxConsumption;
    private Long userId;
}
