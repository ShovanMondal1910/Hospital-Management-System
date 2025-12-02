package controllers;

import models.Room;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Hospital Room Allocation and Management Controller
 * Handles room operations, allocation algorithms, and analytics
 */
public class RoomController {
    private static final String ROOM_FILE = "controllers/data/rooms.txt";
    private List<Room> rooms;

    public RoomController() {
        this.rooms = new ArrayList<>();
        loadRooms();
    }

    // Load rooms from file
    public void loadRooms() {
        rooms.clear();
        List<String> lines = FileIO.readFile(ROOM_FILE);
        for (String line : lines) {
            Room room = Room.fromFileString(line);
            if (room != null) {
                rooms.add(room);
            }
        }
    }

    // Save rooms to file
    public boolean saveRooms() {
        List<String> lines = new ArrayList<>();
        for (Room room : rooms) {
            lines.add(room.toFileString());
        }
        return FileIO.writeFile(ROOM_FILE, lines);
    }

    // Add new room
    public boolean addRoom(Room room) {
        if (getRoomByNumber(room.getRoomNumber()) != null) {
            return false; // Room already exists
        }
        rooms.add(room);
        return saveRooms();
    }

    // Update existing room
    public boolean updateRoom(Room updatedRoom) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getRoomNumber().equals(updatedRoom.getRoomNumber())) {
                rooms.set(i, updatedRoom);
                return saveRooms();
            }
        }
        return false;
    }

    // Delete room
    public boolean deleteRoom(String roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null && room.getOccupiedBeds() == 0) {
            rooms.remove(room);
            return saveRooms();
        }
        return false;
    }

    // Get room by number
    public Room getRoomByNumber(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    // ALLOCATION ALGORITHMS

    /**
     * Find best available room for a patient based on requirements
     */
    public Room findBestRoom(String patientType, boolean needsSpecialCare, double maxBudget) {
        return rooms.stream()
            .filter(room -> room.isAvailable())
            .filter(room -> room.getPricePerDay() <= maxBudget)
            .max(Comparator.comparingDouble(room -> room.calculateAllocationScore(patientType, needsSpecialCare)))
            .orElse(null);
    }

    /**
     * Allocate room to patient
     */
    public boolean allocateRoomToPatient(String roomNumber, String patientId) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null && room.allocateRoom(patientId)) {
            return saveRooms();
        }
        return false;
    }

    /**
     * Deallocate room from patient
     */
    public boolean deallocateRoomFromPatient(String roomNumber, String patientId) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null && room.deallocateRoom(patientId)) {
            return saveRooms();
        }
        return false;
    }

    // SEARCH AND FILTER METHODS

    public List<Room> getAvailableRooms() {
        return rooms.stream()
            .filter(Room::isAvailable)
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsByType(String roomType) {
        return rooms.stream()
            .filter(room -> room.getRoomType().equalsIgnoreCase(roomType))
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsByFloor(String floor) {
        return rooms.stream()
            .filter(room -> room.getFloor() != null && room.getFloor().equals(floor))
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsByPriceRange(double minPrice, double maxPrice) {
        return rooms.stream()
            .filter(room -> room.getPricePerDay() >= minPrice && room.getPricePerDay() <= maxPrice)
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsWithFacility(String facility) {
        return rooms.stream()
            .filter(room -> {
                switch (facility.toLowerCase()) {
                    case "wifi": return room.hasWifi();
                    case "ac": return room.hasAC();
                    case "tv": return room.hasTV();
                    case "oxygen": return room.hasOxygenSupply();
                    case "ventilator": return room.hasVentilator();
                    case "monitoring": return room.hasMonitoringEquipment();
                    default: return false;
                }
            })
            .collect(Collectors.toList());
    }

    // ANALYTICS AND STATISTICS

    public int getTotalRooms() {
        return rooms.size();
    }

    public int getAvailableRoomsCount() {
        return (int) rooms.stream().filter(Room::isAvailable).count();
    }

    public int getOccupiedRoomsCount() {
        return (int) rooms.stream().filter(room -> room.getStatus().equals("Occupied")).count();
    }

    public int getMaintenanceRoomsCount() {
        return (int) rooms.stream().filter(room -> room.getStatus().equals("Maintenance")).count();
    }

    public double getOccupancyRate() {
        if (rooms.isEmpty()) return 0.0;
        int totalBeds = rooms.stream().mapToInt(Room::getBedCapacity).sum();
        int occupiedBeds = rooms.stream().mapToInt(Room::getOccupiedBeds).sum();
        return totalBeds > 0 ? (occupiedBeds * 100.0 / totalBeds) : 0.0;
    }

    public double getAverageRoomPrice() {
        return rooms.stream()
            .mapToDouble(Room::getPricePerDay)
            .average()
            .orElse(0.0);
    }

    public double getTotalRevenue() {
        return rooms.stream()
            .filter(room -> room.getOccupiedBeds() > 0)
            .mapToDouble(room -> room.getPricePerDay() * room.getOccupiedBeds())
            .sum();
    }

    /**
     * Get room allocation summary by type
     */
    public String getRoomAllocationSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("=== ROOM ALLOCATION SUMMARY ===\n");
        summary.append(String.format("Total Rooms: %d\n", getTotalRooms()));
        summary.append(String.format("Available: %d\n", getAvailableRoomsCount()));
        summary.append(String.format("Occupied: %d\n", getOccupiedRoomsCount()));
        summary.append(String.format("Maintenance: %d\n", getMaintenanceRoomsCount()));
        summary.append(String.format("Occupancy Rate: %.2f%%\n", getOccupancyRate()));
        summary.append(String.format("Average Price: $%.2f/day\n", getAverageRoomPrice()));
        summary.append(String.format("Daily Revenue: $%.2f\n", getTotalRevenue()));
        
        return summary.toString();
    }

    /**
     * Get detailed analytics by room type
     */
    public String getAnalyticsByRoomType() {
        StringBuilder analytics = new StringBuilder();
        analytics.append("=== ANALYTICS BY ROOM TYPE ===\n");
        
        List<String> roomTypes = rooms.stream()
            .map(Room::getRoomType)
            .distinct()
            .collect(Collectors.toList());
        
        for (String type : roomTypes) {
            List<Room> typeRooms = getRoomsByType(type);
            int total = typeRooms.size();
            int available = (int) typeRooms.stream().filter(Room::isAvailable).count();
            int occupied = (int) typeRooms.stream().filter(room -> room.getStatus().equals("Occupied")).count();
            double avgPrice = typeRooms.stream().mapToDouble(Room::getPricePerDay).average().orElse(0.0);
            
            analytics.append(String.format("\n%s Rooms:\n", type));
            analytics.append(String.format("  Total: %d | Available: %d | Occupied: %d\n", total, available, occupied));
            analytics.append(String.format("  Average Price: $%.2f/day\n", avgPrice));
        }
        
        return analytics.toString();
    }

    /**
     * Emergency room allocation - finds any available room immediately
     */
    public Room allocateEmergencyRoom(String patientId) {
        // Priority 1: Emergency rooms
        Room emergencyRoom = rooms.stream()
            .filter(room -> room.getRoomType().equals("Emergency") && room.isAvailable())
            .findFirst()
            .orElse(null);
        
        if (emergencyRoom != null) {
            emergencyRoom.allocateRoom(patientId);
            saveRooms();
            return emergencyRoom;
        }
        
        // Priority 2: Any available room
        Room anyRoom = rooms.stream()
            .filter(Room::isAvailable)
            .findFirst()
            .orElse(null);
        
        if (anyRoom != null) {
            anyRoom.allocateRoom(patientId);
            saveRooms();
            return anyRoom;
        }
        
        return null;
    }

    /**
     * Batch allocation for multiple patients
     */
    public List<Room> allocateMultipleRooms(List<String> patientIds, String roomType) {
        List<Room> allocatedRooms = new ArrayList<>();
        List<Room> availableRooms = rooms.stream()
            .filter(Room::isAvailable)
            .filter(room -> roomType == null || room.getRoomType().equals(roomType))
            .collect(Collectors.toList());
        
        for (int i = 0; i < patientIds.size() && i < availableRooms.size(); i++) {
            Room room = availableRooms.get(i);
            if (room.allocateRoom(patientIds.get(i))) {
                allocatedRooms.add(room);
            }
        }
        
        if (!allocatedRooms.isEmpty()) {
            saveRooms();
        }
        
        return allocatedRooms;
    }
}