package java.Controller;


import java.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingController {
    private final Scanner sc;

    public ParkingController(Scanner sc) {
        this.sc = sc;
    }

    public Parking initializeParking() {
        System.out.println("Amar parking Lot!!!!");
        System.out.println("Managed by park++");
        System.out.println("Please enter total no of floors in the parking lot");
        int totalFloors = sc.nextInt();
        List<Floor> parkingFloors = createParkingFloors(totalFloors);
        List<Gate> entryGates = createEntryGates();
        List<Gate> exitGates = createExitGates();
        return Parking.builder()
                .floorList(parkingFloors)
                .entryGates(entryGates)
                .exitGates(exitGates)
                .tickets(Collections.synchronizedList(new ArrayList<>()))
                .build();
    }

    public void displayParkingInfo(Parking parking) {
        System.out.println("Parking info .......");
        System.out.println("=========================================================");
        System.out.println("Floor   VehicleType     Capacity    FreeSlots");

        for (int i = 0; i < parking.getFloorList().size(); i++) {
            Floor floor = parking.getFloorList().get(i);
            System.out.println(i+1 + "       " + VehicleType.TWO_WHEELER+"      " +
                    floor.getCapacityMap().get(VehicleType.TWO_WHEELER)+ "          " + floor.getFreeSlotsMap().get(VehicleType.TWO_WHEELER));
            System.out.println(i+1 + "       " + VehicleType.FOUR_WHEELER+"     " +
                    floor.getCapacityMap().get(VehicleType.FOUR_WHEELER)+ "          " + floor.getFreeSlotsMap().get(VehicleType.FOUR_WHEELER));
        }
        System.out.println("==========================================================");
    }

    private List<Gate> createExitGates() {
        System.out.println("Please enter total no of exit gates");
        int noOfExitGates = sc.nextInt();
        return createGates(GateType.EXIT, noOfExitGates);
    }

    private List<Gate> createEntryGates() {
        System.out.println("Please enter total no of entry gates");
        int noOfEntryGates = sc.nextInt();
        return createGates(GateType.ENTRY, noOfEntryGates);
    }

    private List<Gate> createGates(GateType gateType, int n) {
        List<Gate> gates = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Operator operator = getOperator(gateType, i+1);
            gates.add(Gate.builder()
                    .id(gateType.name() + (i+1))
                    .gateType(gateType)
                    .operator(operator)
                    .build());
        }
        return gates;
    }

    private Operator getOperator(GateType gateType, int i) {
        if(gateType.equals(GateType.EXIT)){
            System.out.println("Enter Operators name for exit gate " + i );
            String name = sc.next();
            return Operator.builder().name(name).build();
        }
        return null;
    }

    private List<Floor> createParkingFloors(int totalFloors) {
        List<Floor> floorList = Collections.synchronizedList(new ArrayList<>());;
        for (int i = 0; i < totalFloors; i++) {
            Map<VehicleType, Integer> capacity = new HashMap<>();
            Map<VehicleType, Integer> FreeSlot = new ConcurrentHashMap<>(); // for thread safety
            Map<VehicleType, List<Slot>> slotMap = new ConcurrentHashMap<>();
            System.out.println("please enter capacity details for the "+ (i+1) + " floor.");
            System.out.println("enter Total Capacity for two wheeler vehicle");
            int twoWheelerVehicleCapacity = sc.nextInt();
            capacity.put(VehicleType.TWO_WHEELER, twoWheelerVehicleCapacity);
            FreeSlot.put(VehicleType.TWO_WHEELER, twoWheelerVehicleCapacity);
            List<Slot> twoWheelersSlots = createSlot(VehicleType.TWO_WHEELER, twoWheelerVehicleCapacity, (i+1));
            slotMap.put(VehicleType.TWO_WHEELER, twoWheelersSlots);
            System.out.println("enter Total Capacity for four wheeler vehicle");
            int fourWheelerVehicleCapacity = sc.nextInt();
            capacity.put(VehicleType.FOUR_WHEELER, fourWheelerVehicleCapacity);
            FreeSlot.put(VehicleType.FOUR_WHEELER, fourWheelerVehicleCapacity);
            List<Slot> fourWheelersSlots = createSlot(VehicleType.FOUR_WHEELER, fourWheelerVehicleCapacity, (i+1));
            slotMap.put(VehicleType.FOUR_WHEELER, fourWheelersSlots);
            floorList.add(Floor.builder()
                    .capacityMap(capacity)
                    .freeSlotsMap(FreeSlot)
                    .slotsMap(slotMap).build());
        }
        return floorList;
    }

    private List<Slot> createSlot(VehicleType type, int capacity, int floor) {
        List<Slot> slots = new ArrayList<>();
        for (int i = 0; i < capacity ; i++) {
            slots.add(Slot.builder()
                    .id(type.name() + "-"+ floor + "-" + (i+1))
                    .status(SlotStatus.FREE)
                    .vehicleType(type).build());
        }
        return slots;
    }
}
