package java.Controller;

import java.factory.FreeSlotFactory;
import java.model.*;
import java.strategy.FreeSlotStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class BookingController {
    private Scanner sc;

    public BookingController(Scanner sc) {
        this.sc = sc;
    }

    public Ticket createEntry(Parking parking) {
        System.out.println("Please choose vehicle type - ");
        System.out.println("Press 1 for two wheeler");
        System.out.println("press 2 for four wheeler");
        int type = sc.nextInt();
        VehicleType vehicleType = type == 1?VehicleType.TWO_WHEELER:VehicleType.FOUR_WHEELER;
        if(!freeSlotAvailable(parking, vehicleType)){
            throw new RuntimeException("Parking is Full .......");
        }
        Vehicle vehicle = getVehicleDetails(vehicleType);
        FreeSlotStrategy freeSlotStrategy = FreeSlotFactory.getFreeSlotInstance(vehicleType);
        Slot slot = freeSlotStrategy.getFreeSlot(vehicle, parking.getFloorList());
        Ticket ticket = Ticket.builder()
                .vehicle(vehicle)
                .entryTime(LocalDateTime.now())
                .parkingSlot(slot).build();
        parking.getTickets().add(ticket);
        return ticket;
    }

    private Vehicle getVehicleDetails(VehicleType type) {
        Owner owner = getOwnerDetails();
        System.out.println("Please enter the vehicle registration number");
        String regNo = sc.next();
        return Vehicle.builder()
                .owner(owner)
                .vehicleType(type)
                .registrationNumber(regNo)
                .build();
    }

    private Owner getOwnerDetails() {
        System.out.println("Please enter your name...");
        String name = sc.next();
        System.out.println("Please enter your mobile number....");
        String mobNo = sc.next();
        return Owner.builder()
                .name(name)
                .mobileNo(mobNo)
                .build();
    }

    private boolean freeSlotAvailable(Parking parking, VehicleType type) {
        List<Floor> floors = parking.getFloorList();
        for(Floor floor : floors){
            if(floor.getFreeSlotsMap().get(type) > 0){
                return true;
            }
        }
        return false;
    }
}
