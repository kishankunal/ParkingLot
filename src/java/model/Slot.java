package java.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class Slot {
    private String id;
    private VehicleType vehicleType;
    private SlotStatus status;
    private Vehicle vehicle;
}
