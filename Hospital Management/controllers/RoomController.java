package controllers;

import models.Room;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RoomController {

    private String roomFilePath = "Hospital Management/controllers/data/Rooms.txt";

    public RoomController() {
        if (!new File("Hospital Management").exists()) {
            roomFilePath = "controllers/data/Rooms.txt";
        }
    }

    // Add a new Room or Bed to the system
    public boolean addRoom(Room room) {
        if (room == null) {
            return false;
        }
        return FileIO.appendToFile(roomFilePath, room.toStringRoom());
    }

    // Find room by Room ID
    public Room getRoomById(String roomID) {
        if (roomID == null || roomID.trim().isEmpty()) {
            return null;
        }

        List<String> lines = FileIO.readFile(roomFilePath);
        for (String line : lines) {
            Room r = parseRoomLine(line);
            if (r != null && r.getRoomID().equalsIgnoreCase(roomID.trim())) {
                return r;
            }
        }
        return null;
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        List<Room> list = new ArrayList<>();
        List<String> lines = FileIO.readFile(roomFilePath);
        for (String line : lines) {
            Room r = parseRoomLine(line);
            if (r != null) {
                list.add(r);
            }
        }
        return list;
    }

    // Get rooms by Status (Available, Occupied, Maintenance)
    public List<Room> getRoomsByStatus(String status) {
        if (status == null || status.trim().isEmpty() || status.equalsIgnoreCase("All Statuses")) {
            return getAllRooms();
        }

        List<Room> list = new ArrayList<>();
        List<String> lines = FileIO.readFile(roomFilePath);
        for (String line : lines) {
            Room r = parseRoomLine(line);
            if (r != null && r.getStatus() != null && r.getStatus().equalsIgnoreCase(status.trim())) {
                list.add(r);
            }
        }
        return list;
    }

    // Get all available rooms
    public List<Room> getAvailableRooms() {
        return getRoomsByStatus("Available");
    }

    // Get all occupied rooms
    public List<Room> getOccupiedRooms() {
        return getRoomsByStatus("Occupied");
    }

    // Admit a patient to a room
    public boolean admitPatient(String roomID, String patientID, String patientName, String admissionDate) {
        Room room = getRoomById(roomID);
        if (room == null || !"Available".equalsIgnoreCase(room.getStatus())) {
            return false;
        }

        room.setStatus("Occupied");
        room.setPatientID(patientID.trim());
        room.setPatientName(patientName.trim());
        room.setAdmissionDate(admissionDate.trim());

        return updateRoom(room);
    }

    // Discharge a patient and mark the room/bed as Available
    public boolean dischargePatient(String roomID) {
        Room room = getRoomById(roomID);
        if (room == null) {
            return false;
        }

        room.setStatus("Available");
        room.setPatientID("None");
        room.setPatientName("None");
        room.setAdmissionDate("N/A");

        return updateRoom(room);
    }

    // Change room status (e.g. mark under Maintenance or back to Available)
    public boolean setRoomStatus(String roomID, String newStatus) {
        Room room = getRoomById(roomID);
        if (room != null) {
            room.setStatus(newStatus.trim());
            if (!"Occupied".equalsIgnoreCase(newStatus)) {
                room.setPatientID("None");
                room.setPatientName("None");
                room.setAdmissionDate("N/A");
            }
            return updateRoom(room);
        }
        return false;
    }

    // Update existing room record
    public boolean updateRoom(Room updatedRoom) {
        if (updatedRoom == null || updatedRoom.getRoomID() == null) {
            return false;
        }

        String targetId = updatedRoom.getRoomID().trim();
        List<String> lines = FileIO.readFile(roomFilePath);
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            Room r = parseRoomLine(lines.get(i));
            if (r != null && r.getRoomID().equalsIgnoreCase(targetId)) {
                lines.set(i, updatedRoom.toStringRoom());
                found = true;
                break;
            }
        }

        if (found) {
            return FileIO.writeFile(roomFilePath, lines);
        }
        return false;
    }

    // Delete a room/bed from the system
    public boolean deleteRoom(String roomID) {
        if (roomID == null || roomID.trim().isEmpty()) {
            return false;
        }

        String targetId = roomID.trim();
        List<String> lines = FileIO.readFile(roomFilePath);
        boolean found = false;
        List<String> updated = new ArrayList<>();

        for (String line : lines) {
            Room r = parseRoomLine(line);
            if (r != null && r.getRoomID().equalsIgnoreCase(targetId)) {
                found = true;
            } else {
                updated.add(line);
            }
        }

        if (found) {
            return FileIO.writeFile(roomFilePath, updated);
        }
        return false;
    }

    // CSV parsing helper
    private Room parseRoomLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split(",");
        if (parts.length >= 7) {
            String roomId = parts[0].trim();
            String roomType = parts[1].trim();
            String status = parts[2].trim();
            String patientId = parts[3].trim();
            String patientName = parts[4].trim();
            double charge = 0;
            try {
                charge = Double.parseDouble(parts[5].trim());
            } catch (NumberFormatException ignored) {
            }
            String admissionDate = parts[6].trim();

            return new Room(roomId, roomType, status, patientId, patientName, charge, admissionDate);
        }
        return null;
    }
}
