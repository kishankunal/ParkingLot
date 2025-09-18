package java.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Builder
@Data
public class Floor {
    private Map<VehicleType, Integer> capacityMap;
    private Map<VehicleType, Integer> freeSlotsMap;
    private Map<VehicleType, List<Slot>> slotsMap;
}
