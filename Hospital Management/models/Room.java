package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Comprehensive Hospital Room Management System
 * Handles room allocation, facilities, and patient assignment
 */
public class Room {
    // Basic Room Information
    private String roomNumber;
    private String roomType;        // Single, Double, Suite, ICU, Emergency, Operating, Maternity
    private double pricePerDay;
    private int bedCapacity;
    private int occupiedBeds;
    private String status;          // Available, Occupied, Maintenance, Reserved, Cleaning
    
    // Room Facilities
    private boolean hasWifi;
    private boolean hasAC;
    private boolean hasTV;
    private boolean hasPrivateBathroom;
    private boolean hasOxygenSupply;
    private boolean hasVentilator;
    private boolean hasMonitoringEquipment;
    private boolean hasEmergencyButton;
    private boolean hasRefrigerator;
    private boolean hasAttendantBed;
    
    // Room Details
    private String floor;
    private String wing;            // North, South, East, West
    private double roomSize;        // in square meters
    private String viewType;        // Garden, City, Courtyard, None
    
    // Patient Assignment
    private List<String> assignedPatientIds;
    private String assignedDoctorId;
    private String assignedNurseId;
    
    // Allocation & Booking
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private LocalDateTime lastCleaningTime;
    private LocalDateTime lastMaintenanceTime;
    
    // Additional Services
    private boolean hasMealService;
    private boolean hasLaundryService;
    private boolean hasPharmacyAccess;
    private String specialEquipment;  // Dialysis, X-Ray, etc.
    
    // Room Rating & Notes
    private double rating;
    private String notes;
    private int priorityLevel;      // 1-5, for emergency allocation

    // Constructors
    public Room() {
        this.assignedPatientIds = new ArrayList<>();
        this.occupiedBeds = 0;
        this.status = "Available";
        this.rating = 0.0;
        this.priorityLevel = 3;
    }

    public Room(String roomNumber, String roomType, double pricePerDay, int bedCapacity) {
        this();
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.bedCapacity = bedCapacity;
    }

    // Full Constructor for comprehensive room setup
    public Room(String roomNumber, String roomType, double pricePerDay, int bedCapacity,
                boolean hasWifi, boolean hasAC, boolean hasTV, String floor, String wing) {
        this(roomNumber, roomType, pricePerDay, bedCapacity);
        this.hasWifi = hasWifi;
        this.hasAC = hasAC;
        this.hasTV = hasTV;
        this.floor = floor;
        this.wing = wing;
    }

    // Room Allocation Methods
    public boolean allocateRoom(String patientId) {
        if (isAvailable() && occupiedBeds < bedCapacity) {
            assignedPatientIds.add(patientId);
            occupiedBeds++;
            if (occupiedBeds >= bedCapacity) {
                status = "Occupied";
            } else if (occupiedBeds > 0 && occupiedBeds < bedCapacity) {
                status = "Available"; // Partially occupied but still available
            }
            if (checkInTime == null) {
                checkInTime = LocalDateTime.now();
            }
            return true;
        }
        return false;
    }

    public boolean deallocateRoom(String patientId) {
        if (assignedPatientIds.remove(patientId)) {
            occupiedBeds--;
            if (occupiedBeds == 0) {
                // Mark as Available immediately (cleaning can be tracked separately if needed)
                status = "Available";
                checkOutTime = LocalDateTime.now();
            } else if (occupiedBeds < bedCapacity) {
                status = "Available";
            }
            return true;
        }
        return false;
    }

    public boolean isAvailable() {
        // Room is available if it's not in maintenance/cleaning and has free beds
        return !status.equals("Maintenance") && !status.equals("Cleaning") && 
               !status.equals("Reserved") && occupiedBeds < bedCapacity;
    }

    public boolean isFullyOccupied() {
        return occupiedBeds >= bedCapacity;
    }

    public int getAvailableBeds() {
        return bedCapacity - occupiedBeds;
    }

    // Room Maintenance
    public void markForMaintenance() {
        this.status = "Maintenance";
        this.lastMaintenanceTime = LocalDateTime.now();
    }

    public void markForCleaning() {
        this.status = "Cleaning";
        this.lastCleaningTime = LocalDateTime.now();
    }

    public void markAsAvailable() {
        if (occupiedBeds == 0) {
            this.status = "Available";
        }
    }

    // Calculate Room Score for Allocation Algorithm
    public double calculateAllocationScore(String patientType, boolean needsSpecialCare) {
        double score = 0.0;
        
        // Room availability
        if (isAvailable()) score += 50;
        
        // Match room type with patient needs
        if (patientType.equals("ICU") && roomType.equals("ICU")) score += 100;
        if (patientType.equals("Emergency") && roomType.equals("Emergency")) score += 100;
        
        // Facilities score
        if (needsSpecialCare) {
            if (hasOxygenSupply) score += 20;
            if (hasVentilator) score += 30;
            if (hasMonitoringEquipment) score += 25;
        }
        
        // Priority and rating
        score += priorityLevel * 5;
        score += rating * 2;
        
        return score;
    }

    // File I/O Format
    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        return String.format("%s,%s,%.2f,%d,%d,%s,%b,%b,%b,%b,%b,%b,%b,%b,%b,%b,%s,%s,%.2f,%s,%s,%s,%s,%s,%s,%b,%b,%b,%s,%.2f,%s,%d",
            roomNumber, roomType, pricePerDay, bedCapacity, occupiedBeds, status,
            hasWifi, hasAC, hasTV, hasPrivateBathroom, hasOxygenSupply, hasVentilator,
            hasMonitoringEquipment, hasEmergencyButton, hasRefrigerator, hasAttendantBed,
            floor, wing, roomSize, viewType,
            String.join(";", assignedPatientIds),
            assignedDoctorId != null ? assignedDoctorId : "",
            assignedNurseId != null ? assignedNurseId : "",
            checkInTime != null ? checkInTime.format(formatter) : "",
            checkOutTime != null ? checkOutTime.format(formatter) : "",
            hasMealService, hasLaundryService, hasPharmacyAccess,
            specialEquipment != null ? specialEquipment : "",
            rating, notes != null ? notes : "", priorityLevel
        );
    }

    public static Room fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 31) return null;
        
        Room room = new Room();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        
        room.roomNumber = parts[0];
        room.roomType = parts[1];
        room.pricePerDay = Double.parseDouble(parts[2]);
        room.bedCapacity = Integer.parseInt(parts[3]);
        room.occupiedBeds = Integer.parseInt(parts[4]);
        room.status = parts[5];
        room.hasWifi = Boolean.parseBoolean(parts[6]);
        room.hasAC = Boolean.parseBoolean(parts[7]);
        room.hasTV = Boolean.parseBoolean(parts[8]);
        room.hasPrivateBathroom = Boolean.parseBoolean(parts[9]);
        room.hasOxygenSupply = Boolean.parseBoolean(parts[10]);
        room.hasVentilator = Boolean.parseBoolean(parts[11]);
        room.hasMonitoringEquipment = Boolean.parseBoolean(parts[12]);
        room.hasEmergencyButton = Boolean.parseBoolean(parts[13]);
        room.hasRefrigerator = Boolean.parseBoolean(parts[14]);
        room.hasAttendantBed = Boolean.parseBoolean(parts[15]);
        room.floor = parts[16];
        room.wing = parts[17];
        room.roomSize = Double.parseDouble(parts[18]);
        room.viewType = parts[19];
        
        if (!parts[20].isEmpty()) {
            String[] patientIds = parts[20].split(";");
            for (String id : patientIds) {
                if (!id.isEmpty()) room.assignedPatientIds.add(id);
            }
        }
        
        room.assignedDoctorId = parts[21].isEmpty() ? null : parts[21];
        room.assignedNurseId = parts[22].isEmpty() ? null : parts[22];
        room.checkInTime = parts[23].isEmpty() ? null : LocalDateTime.parse(parts[23], formatter);
        room.checkOutTime = parts[24].isEmpty() ? null : LocalDateTime.parse(parts[24], formatter);
        room.hasMealService = Boolean.parseBoolean(parts[25]);
        room.hasLaundryService = Boolean.parseBoolean(parts[26]);
        room.hasPharmacyAccess = Boolean.parseBoolean(parts[27]);
        room.specialEquipment = parts[28].isEmpty() ? null : parts[28];
        room.rating = Double.parseDouble(parts[29]);
        room.notes = parts[30].isEmpty() ? null : parts[30];
        room.priorityLevel = Integer.parseInt(parts[31]);
        
        return room;
    }

    // Getters and Setters
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }

    public int getBedCapacity() { return bedCapacity; }
    public void setBedCapacity(int bedCapacity) { this.bedCapacity = bedCapacity; }

    public int getOccupiedBeds() { return occupiedBeds; }
    public void setOccupiedBeds(int occupiedBeds) { this.occupiedBeds = occupiedBeds; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean hasWifi() { return hasWifi; }
    public void setHasWifi(boolean hasWifi) { this.hasWifi = hasWifi; }

    public boolean hasAC() { return hasAC; }
    public void setHasAC(boolean hasAC) { this.hasAC = hasAC; }

    public boolean hasTV() { return hasTV; }
    public void setHasTV(boolean hasTV) { this.hasTV = hasTV; }

    public boolean hasPrivateBathroom() { return hasPrivateBathroom; }
    public void setHasPrivateBathroom(boolean hasPrivateBathroom) { this.hasPrivateBathroom = hasPrivateBathroom; }

    public boolean hasOxygenSupply() { return hasOxygenSupply; }
    public void setHasOxygenSupply(boolean hasOxygenSupply) { this.hasOxygenSupply = hasOxygenSupply; }

    public boolean hasVentilator() { return hasVentilator; }
    public void setHasVentilator(boolean hasVentilator) { this.hasVentilator = hasVentilator; }

    public boolean hasMonitoringEquipment() { return hasMonitoringEquipment; }
    public void setHasMonitoringEquipment(boolean hasMonitoringEquipment) { this.hasMonitoringEquipment = hasMonitoringEquipment; }

    public boolean hasEmergencyButton() { return hasEmergencyButton; }
    public void setHasEmergencyButton(boolean hasEmergencyButton) { this.hasEmergencyButton = hasEmergencyButton; }

    public boolean hasRefrigerator() { return hasRefrigerator; }
    public void setHasRefrigerator(boolean hasRefrigerator) { this.hasRefrigerator = hasRefrigerator; }

    public boolean hasAttendantBed() { return hasAttendantBed; }
    public void setHasAttendantBed(boolean hasAttendantBed) { this.hasAttendantBed = hasAttendantBed; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public String getWing() { return wing; }
    public void setWing(String wing) { this.wing = wing; }

    public double getRoomSize() { return roomSize; }
    public void setRoomSize(double roomSize) { this.roomSize = roomSize; }

    public String getViewType() { return viewType; }
    public void setViewType(String viewType) { this.viewType = viewType; }

    public List<String> getAssignedPatientIds() { return assignedPatientIds; }
    public void setAssignedPatientIds(List<String> assignedPatientIds) { this.assignedPatientIds = assignedPatientIds; }

    public String getAssignedDoctorId() { return assignedDoctorId; }
    public void setAssignedDoctorId(String assignedDoctorId) { this.assignedDoctorId = assignedDoctorId; }

    public String getAssignedNurseId() { return assignedNurseId; }
    public void setAssignedNurseId(String assignedNurseId) { this.assignedNurseId = assignedNurseId; }

    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }

    public LocalDateTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalDateTime checkOutTime) { this.checkOutTime = checkOutTime; }

    public LocalDateTime getLastCleaningTime() { return lastCleaningTime; }
    public void setLastCleaningTime(LocalDateTime lastCleaningTime) { this.lastCleaningTime = lastCleaningTime; }

    public LocalDateTime getLastMaintenanceTime() { return lastMaintenanceTime; }
    public void setLastMaintenanceTime(LocalDateTime lastMaintenanceTime) { this.lastMaintenanceTime = lastMaintenanceTime; }

    public boolean hasMealService() { return hasMealService; }
    public void setHasMealService(boolean hasMealService) { this.hasMealService = hasMealService; }

    public boolean hasLaundryService() { return hasLaundryService; }
    public void setHasLaundryService(boolean hasLaundryService) { this.hasLaundryService = hasLaundryService; }

    public boolean hasPharmacyAccess() { return hasPharmacyAccess; }
    public void setHasPharmacyAccess(boolean hasPharmacyAccess) { this.hasPharmacyAccess = hasPharmacyAccess; }

    public String getSpecialEquipment() { return specialEquipment; }
    public void setSpecialEquipment(String specialEquipment) { this.specialEquipment = specialEquipment; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public int getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(int priorityLevel) { this.priorityLevel = priorityLevel; }

    @Override
    public String toString() {
        return String.format("Room %s [%s] - %s - $%.2f/day - Beds: %d/%d - Status: %s",
            roomNumber, roomType, floor, pricePerDay, occupiedBeds, bedCapacity, status);
    }
}
