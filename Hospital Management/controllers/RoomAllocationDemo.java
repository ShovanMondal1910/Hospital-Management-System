package controllers;

import models.Room;
import java.util.List;

/**
 * Demo class showing hospital room allocation system usage
 * Demonstrates various room management and allocation scenarios
 */
public class RoomAllocationDemo {
    
    public static void main(String[] args) {
        RoomController controller = new RoomController();
        
        // Example 1: Create comprehensive hospital rooms
        System.out.println("=== CREATING SAMPLE ROOMS ===\n");
        createSampleRooms(controller);
        
        // Example 2: View all rooms
        System.out.println("\n=== ALL ROOMS ===");
        displayAllRooms(controller);
        
        // Example 3: Room allocation
        System.out.println("\n=== ROOM ALLOCATION ===");
        demonstrateAllocation(controller);
        
        // Example 4: Search and filter
        System.out.println("\n=== SEARCH & FILTER ===");
        demonstrateSearchFilter(controller);
        
        // Example 5: Analytics
        System.out.println("\n=== ANALYTICS ===");
        displayAnalytics(controller);
        
        // Example 6: Emergency allocation
        System.out.println("\n=== EMERGENCY ALLOCATION ===");
        demonstrateEmergencyAllocation(controller);
    }
    
    private static void createSampleRooms(RoomController controller) {
        // ICU Room with full medical equipment
        Room icu1 = new Room("ICU-101", "ICU", 500.0, 1);
        icu1.setFloor("1st Floor");
        icu1.setWing("North");
        icu1.setHasOxygenSupply(true);
        icu1.setHasVentilator(true);
        icu1.setHasMonitoringEquipment(true);
        icu1.setHasEmergencyButton(true);
        icu1.setHasAC(true);
        icu1.setPriorityLevel(5);
        controller.addRoom(icu1);
        System.out.println("Created: " + icu1);
        
        // Luxury Suite
        Room suite1 = new Room("S-201", "Suite", 350.0, 1);
        suite1.setFloor("2nd Floor");
        suite1.setWing("South");
        suite1.setHasWifi(true);
        suite1.setHasAC(true);
        suite1.setHasTV(true);
        suite1.setHasPrivateBathroom(true);
        suite1.setHasRefrigerator(true);
        suite1.setHasAttendantBed(true);
        suite1.setHasMealService(true);
        suite1.setHasLaundryService(true);
        suite1.setRoomSize(45.0);
        suite1.setViewType("Garden");
        controller.addRoom(suite1);
        System.out.println("Created: " + suite1);
        
        // Standard Single Room
        Room single1 = new Room("R-301", "Single", 150.0, 1);
        single1.setFloor("3rd Floor");
        single1.setWing("East");
        single1.setHasWifi(true);
        single1.setHasAC(true);
        single1.setHasTV(true);
        single1.setHasEmergencyButton(true);
        single1.setRoomSize(25.0);
        controller.addRoom(single1);
        System.out.println("Created: " + single1);
        
        // Double Room
        Room double1 = new Room("R-302", "Double", 200.0, 2);
        double1.setFloor("3rd Floor");
        double1.setWing("East");
        double1.setHasWifi(true);
        double1.setHasAC(true);
        double1.setHasTV(true);
        double1.setRoomSize(35.0);
        controller.addRoom(double1);
        System.out.println("Created: " + double1);
        
        // Emergency Room
        Room emergency1 = new Room("ER-001", "Emergency", 400.0, 1);
        emergency1.setFloor("Ground Floor");
        emergency1.setWing("West");
        emergency1.setHasOxygenSupply(true);
        emergency1.setHasMonitoringEquipment(true);
        emergency1.setHasEmergencyButton(true);
        emergency1.setPriorityLevel(5);
        controller.addRoom(emergency1);
        System.out.println("Created: " + emergency1);
    }
    
    private static void displayAllRooms(RoomController controller) {
        List<Room> allRooms = controller.getAllRooms();
        for (Room room : allRooms) {
            System.out.println(room);
        }
    }
    
    private static void demonstrateAllocation(RoomController controller) {
        // Allocate patient to specific room
        System.out.println("Allocating patient P001 to room R-301...");
        boolean success = controller.allocateRoomToPatient("R-301", "P001");
        System.out.println("Allocation " + (success ? "successful" : "failed"));
        
        // Find best room for patient with special needs
        System.out.println("\nFinding best room for ICU patient with budget $600...");
        Room bestRoom = controller.findBestRoom("ICU", true, 600.0);
        if (bestRoom != null) {
            System.out.println("Best match: " + bestRoom);
            controller.allocateRoomToPatient(bestRoom.getRoomNumber(), "P002");
            System.out.println("Allocated patient P002 to " + bestRoom.getRoomNumber());
        }
        
        // Allocate to double room
        System.out.println("\nAllocating two patients to double room R-302...");
        controller.allocateRoomToPatient("R-302", "P003");
        controller.allocateRoomToPatient("R-302", "P004");
        Room doubleRoom = controller.getRoomByNumber("R-302");
        System.out.println("Room R-302 status: " + doubleRoom.getStatus() + 
                         " (Occupied: " + doubleRoom.getOccupiedBeds() + "/" + 
                         doubleRoom.getBedCapacity() + ")");
    }
    
    private static void demonstrateSearchFilter(RoomController controller) {
        // Available rooms
        System.out.println("Available rooms: " + controller.getAvailableRoomsCount());
        
        // Rooms by type
        List<Room> suites = controller.getRoomsByType("Suite");
        System.out.println("Suite rooms: " + suites.size());
        
        // Rooms by price range
        List<Room> affordableRooms = controller.getRoomsByPriceRange(100.0, 200.0);
        System.out.println("Rooms between $100-$200: " + affordableRooms.size());
        
        // Rooms with WiFi
        List<Room> wifiRooms = controller.getRoomsWithFacility("wifi");
        System.out.println("Rooms with WiFi: " + wifiRooms.size());
        
        // Rooms with ventilator
        List<Room> ventilatorRooms = controller.getRoomsWithFacility("ventilator");
        System.out.println("Rooms with Ventilator: " + ventilatorRooms.size());
    }
    
    private static void displayAnalytics(RoomController controller) {
        System.out.println(controller.getRoomAllocationSummary());
        System.out.println(controller.getAnalyticsByRoomType());
    }
    
    private static void demonstrateEmergencyAllocation(RoomController controller) {
        System.out.println("Emergency patient P999 needs immediate room...");
        Room emergencyRoom = controller.allocateEmergencyRoom("P999");
        if (emergencyRoom != null) {
            System.out.println("Emergency allocation successful: " + emergencyRoom);
        } else {
            System.out.println("No rooms available for emergency!");
        }
    }
}
