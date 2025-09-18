package java.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class Parking {
    private List<Floor> floorList;
    private List<Gate> entryGates;
    private List<Gate> exitGates;
    private List<Ticket> tickets;

    public void displayParkedCars() {
        // Print the header using format specifiers for alignment
        System.out.printf("%-5s %-22s %-18s %-10s %-12s %-20s%n",
                "S.no", "Entry Time", "Vehicle Type", "Slot ID", "Reg No", "Owner Name");

        // Use a counter for the serial number
        int n = 1;

        // Iterate through the tickets and print each line
        for (Ticket ticket : this.getTickets()) {
            // Get the slot object to avoid multiple method calls
            Slot slot = ticket.getParkingSlot();

            // Print the data using format specifiers
            System.out.printf("%-5d %-22s %-18s %-10s %-12s %-20s%n",
                    n++,
                    ticket.getEntryTime(),
                    slot.getVehicleType().name(),
                    slot.getId(),
                    slot.getVehicle().getRegistrationNumber(),
                    slot.getVehicle().getOwner().getName());
        }
    }

    public void displayParkingInfo() {
        System.out.println("Parking info .......");
        System.out.println("=========================================================");
        System.out.printf("%-7s %-18s %-12s %-12s%n",
                "Floor", "Vehicle Type", "Capacity", "Free Slots");
        System.out.println("==========================================================");
        int i = 1;
        for (Floor floor : this.getFloorList()) {
            for (VehicleType type : floor.getCapacityMap().keySet()) {
                System.out.printf("%-7s %-18s %-12s %-12s%n",
                        "Floor " + i++,
                        type.name(),
                        floor.getCapacityMap().get(type),
                        floor.getFreeSlotsMap().get(type));
            }
        }
    }
}
