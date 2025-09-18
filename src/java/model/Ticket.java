package java.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Data
public class Ticket {
    private LocalDateTime entryTime;
    private Vehicle vehicle;
    private Slot parkingSlot;
    public void printTicket() {
        System.out.println("=================================================");
        System.out.println("               PARKING TICKET                    ");
        System.out.println("=================================================");
        System.out.printf("  Entry Time         : %s%n", this.getEntryTime());
        System.out.printf("  Slot ID            : %s%n", this.getParkingSlot().getId());
        System.out.printf("  Vehicle Reg. No.   : %s%n", this.getVehicle().getRegistrationNumber());
        System.out.println("-------------------------------------------------");
        System.out.printf("  Owner Name         : %s%n", this.getVehicle().getOwner().getName());
        System.out.printf("  Owner Mobile No.   : %s%n", this.getVehicle().getOwner().getMobileNo());
        System.out.println("=================================================");
    }
}
