package java.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class Vehicle {
    private String registrationNumber;
    private Owner owner;
    private VehicleType vehicleType;
}
