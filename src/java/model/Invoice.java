package java.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Duration;
import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@Builder
public class Invoice {
    private String id;
    private Ticket ticket;
    private Gate exitGate;
    private LocalDateTime exitTime;
    private int amount;
    private PaymentStatus paymentStatus;
    private PaymentMode paymentMode;


    public void printInvoice() {
        System.out.println("-------------------- INVOICE --------------------");
        System.out.println("Invoice ID       : " + this.id);
        System.out.println("Exit Time        : " + this.exitTime);
        System.out.println("Amount Due       : $" + this.amount);
        System.out.println("Payment Status   : " + this.paymentStatus);
        System.out.println("Payment Mode     : " + this.paymentMode);
        System.out.println("Ticket ID        : " + this.ticket.getParkingSlot().getId());
        System.out.println("Vehicle Number   : " + this.ticket.getVehicle().getRegistrationNumber());
        System.out.println("Vehicle Type     : " + this.ticket.getVehicle().getVehicleType());
        System.out.println("Entry Time       : " + this.ticket.getEntryTime());
        System.out.println("Parked Slot      : " + this.ticket.getParkingSlot().getId());
        System.out.println("Exit Gate        : " + this.exitGate.getId());

        // Calculate and print the duration of the stay
        Duration duration = Duration.between(this.ticket.getEntryTime(), this.exitTime);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        System.out.printf("Duration of Stay : %d hours, %d minutes, %d seconds%n", hours, minutes, seconds);
        System.out.println("-------------------------------------------------");
    }
}
