package java.Controller;

import java.factory.FeeCalculatorFactory;
import java.factory.PaymentFactory;
import java.model.*;
import java.strategy.FeeCalculatorStrategy;
import java.strategy.PaymentStrategy;

import java.time.LocalDateTime;
import java.util.Scanner;

public class ExitController {
    private Scanner sc;

    public ExitController(Scanner sc) {
        this.sc = sc;
    }

    public Invoice generateInvoice(Parking parking) {
        System.out.println("Please enter the exit gate");
        int exitGate = sc.nextInt(); //TODO: add validation on exit gate
        System.out.println("Please enter your vehicle registration number");
        String regNo = sc.next();
        Ticket ticket = getTicketByVehicleRegNo(regNo, parking);
        int amount = getParkingCharges(ticket);
        PaymentMode mode = getPaymentMode();
        return Invoice.builder()
                .id(ticket.getParkingSlot().getId())
                .exitTime(LocalDateTime.now())
                .amount(amount)
                .exitGate(parking.getExitGates().get(exitGate-1))
                .paymentMode(mode)
                .paymentStatus(PaymentStatus.UNPAID)
                .ticket(ticket)
                .build();
    }

    private PaymentMode getPaymentMode() {
        System.out.println("Please enter the payment mode");
        System.out.println("press 1 for cash");
        System.out.println("press 2 for upi");
        System.out.println("press 3 for card");
        System.out.println("press 4 for bitcoin");
        System.out.println("press 5 if you have pass");
        int n = sc.nextInt();
        return switch (n) {
            case 1 -> PaymentMode.CASH;
            case 2 -> PaymentMode.UPI;
            case 3 -> PaymentMode.CARDS;
            case 4 -> PaymentMode.BITCOIN;
            case 5 -> PaymentMode.PASS_CREDITS;
            default -> throw new IllegalStateException("Unexpected value: " + n);
        };
    }

    private int getParkingCharges(Ticket ticket) {
        FeeCalculatorStrategy feeCalculatorStrategy = FeeCalculatorFactory.getFeeCalStrategy(ticket.getVehicle().getVehicleType());
        return feeCalculatorStrategy.calculateFee(ticket);
    }

    private Ticket getTicketByVehicleRegNo(String regNo, Parking parking) {
        for(Ticket ticket : parking.getTickets()){
            if(ticket.getVehicle().getRegistrationNumber().equalsIgnoreCase(regNo)){
                return ticket;
            }
        }
        throw new RuntimeException("Invalid Registration Number");
    }



    public void takePayments(Invoice invoice) {
        PaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(invoice.getPaymentMode());
        paymentStrategy.pay(invoice);
    }

    public void exitVehicle(Invoice invoice, Parking parking) {
        if(invoice.getPaymentStatus().equals(PaymentStatus.PAID)){
            Ticket ticket = invoice.getTicket();
            parking.getTickets().remove(ticket);
            ticket.getParkingSlot().setVehicle(null);
            ticket.getParkingSlot().setStatus(SlotStatus.FREE);
            invoice.printInvoice();
            System.out.println("Please visit us again.....");
        }else {
            System.out.println("Payment is not yet done.... Please try again......");
        }
    }
}
