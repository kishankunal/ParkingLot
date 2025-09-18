package java;

import java.Controller.BookingController;
import java.Controller.ExitController;
import java.Controller.ParkingController;
import java.model.Invoice;
import java.model.Parking;
import java.model.Ticket;

import java.util.Scanner;

public class ParkingLot {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingController parkingController = new ParkingController(sc);
        BookingController bookingController = new BookingController(sc);
        ExitController exitController = new ExitController(sc);
        Parking parking = parkingController.initializeParking();
        boolean flag = true;

        while(flag) {
            parking.displayParkingInfo();
            System.out.println("Press 1 - for vehicle park");
            System.out.println("Press 2  - for parking closed");
            System.out.println("Press 3 - to check details of all parked Vehicles");
            System.out.println("Press 4 - to take out your vehicle");
            int n = sc.nextInt();
            switch (n) {
                case 1 -> {
                    Ticket ticket = bookingController.createEntry(parking);
                    ticket.printTicket();
                }
                case 2 -> flag = false;
                case 3 -> parking.displayParkedCars();
                case 4 -> {
                    Invoice invoice = exitController.generateInvoice(parking);
                    invoice.printInvoice();
                    exitController.takePayments(invoice);
                    exitController.exitVehicle(invoice, parking);
                }
            }
        }
    }
}
