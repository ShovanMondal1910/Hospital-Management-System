package controllers;

import models.Staff;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class StaffController {

    private String staffFilePath = "Hospital Management/controllers/data/Staffs.txt";
    private String userFilePath = "Hospital Management/controllers/data/Users.txt";

    public StaffController() {
        // Adjust paths if run from inside the "Hospital Management" directory
        if (!new File("Hospital Management").exists()) {
            staffFilePath = "controllers/data/Staffs.txt";
            userFilePath = "controllers/data/Users.txt";
        }
    }

    public boolean addStaff(Staff staff) {
        if (staff == null) {
            return false;
        }

        // Store user authentication data in Users.txt (format: userID, password, email, role=2)
        boolean userSaved = FileIO.appendToFile(userFilePath, staff.toStringUser());

        // Store staff profile data in Staffs.txt (format: userID, name, gender, nid, address, phone, email, joinAs)
        boolean staffSaved = FileIO.appendToFile(staffFilePath, staff.toStringStaff());

        return userSaved && staffSaved;
    }

    // Find and load Staff details by User ID
    public Staff getStaffById(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return null;
        }

        List<String> staffLines = FileIO.readFile(staffFilePath);
        for (String line : staffLines) {
            Staff staff = parseStaffLine(line);
            if (staff != null && staff.getUserID().equalsIgnoreCase(userID.trim())) {
                attachPassword(staff);
                return staff;
            }
        }
        return null;
    }

    // Get all Staff records from Staffs.txt
    public List<Staff> getAllStaff() {
        List<Staff> list = new ArrayList<>();
        List<String> staffLines = FileIO.readFile(staffFilePath);

        for (String line : staffLines) {
            Staff staff = parseStaffLine(line);
            if (staff != null) {
                list.add(staff);
            }
        }
        return list;
    }

    // Update existing Staff record in both Staffs.txt and Users.txt
    // Preserves existing password in Users.txt (password cannot be changed here)
    public boolean updateStaff(Staff updatedStaff) {
        if (updatedStaff == null || updatedStaff.getUserID() == null) {
            return false;
        }

        String targetId = updatedStaff.getUserID().trim();

        // 1. Update Staffs.txt
        List<String> staffLines = FileIO.readFile(staffFilePath);
        boolean staffFound = false;
        for (int i = 0; i < staffLines.size(); i++) {
            Staff staff = parseStaffLine(staffLines.get(i));
            if (staff != null && staff.getUserID().equalsIgnoreCase(targetId)) {
                staffLines.set(i, updatedStaff.toStringStaff());
                staffFound = true;
                break;
            }
        }

        // 2. Update Users.txt (Preserve original password)
        List<String> userLines = FileIO.readFile(userFilePath);
        boolean userFound = false;
        for (int i = 0; i < userLines.size(); i++) {
            String line = userLines.get(i);
            String uId = "";
            String existingPassword = "";

            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
                existingPassword = extractValue(line, "Password:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
                if (parts.length > 1) existingPassword = parts[1].trim();
            }

            if (uId.equalsIgnoreCase(targetId)) {
                updatedStaff.setPassword(existingPassword); // Retain original password
                userLines.set(i, updatedStaff.toStringUser());
                userFound = true;
                break;
            }
        }

        if (staffFound && userFound) {
            return FileIO.writeFile(staffFilePath, staffLines) && FileIO.writeFile(userFilePath, userLines);
        }

        return false;
    }

    // Delete a Staff record from both Staffs.txt and Users.txt
    public boolean deleteStaff(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return false;
        }

        String targetId = userID.trim();

        // 1. Remove from Staffs.txt
        List<String> staffLines = FileIO.readFile(staffFilePath);
        boolean staffFound = false;
        List<String> updatedStaffLines = new ArrayList<>();
        for (String line : staffLines) {
            Staff s = parseStaffLine(line);
            if (s != null && s.getUserID().equalsIgnoreCase(targetId)) {
                staffFound = true;
            } else {
                updatedStaffLines.add(line);
            }
        }

        // 2. Remove from Users.txt
        List<String> userLines = FileIO.readFile(userFilePath);
        boolean userFound = false;
        List<String> updatedUserLines = new ArrayList<>();
        for (String line : userLines) {
            String uId = "";
            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
            }

            if (uId.equalsIgnoreCase(targetId)) {
                userFound = true;
            } else {
                updatedUserLines.add(line);
            }
        }

        if (staffFound || userFound) {
            boolean staffFileUpdated = FileIO.writeFile(staffFilePath, updatedStaffLines);
            boolean userFileUpdated = FileIO.writeFile(userFilePath, updatedUserLines);
            return staffFileUpdated && userFileUpdated;
        }

        return false;
    }

    // Parse a line from Staffs.txt supporting commas inside Address
    private Staff parseStaffLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        if (line.contains("User ID:")) {
            String userID = extractValue(line, "User ID:");
            String name = extractValue(line, "Name:");
            String gender = extractValue(line, "Gender:");
            String nid = extractValue(line, "NID:");
            String address = extractValue(line, "Address:");
            String phone = extractValue(line, "Phone Number:");
            String email = extractValue(line, "Email:");
            String joinAs = extractValue(line, "Join As:");
            return new Staff(userID, name, gender, nid, address, phone, email, joinAs);
        } else {
            String[] parts = line.split(",");
            if (parts.length >= 8) {
                // Fixed positions from the start
                String userID = parts[0].trim();
                String name = parts[1].trim();
                String gender = parts[2].trim();
                String nid = parts[3].trim();

                // Fixed positions from the end
                String joinAs = parts[parts.length - 1].trim();
                String email = parts[parts.length - 2].trim();
                String phone = parts[parts.length - 3].trim();

                // All elements between index 4 and (length - 4) belong to Address
                StringBuilder addressBuilder = new StringBuilder();
                for (int i = 4; i <= parts.length - 4; i++) {
                    if (addressBuilder.length() > 0) {
                        addressBuilder.append(", ");
                    }
                    addressBuilder.append(parts[i].trim());
                }
                String address = addressBuilder.toString();

                return new Staff(userID, name, gender, nid, address, phone, email, joinAs);
            }
        }
        return null;
    }

    // Attach password from Users.txt to a Staff object
    private void attachPassword(Staff staff) {
        List<String> userLines = FileIO.readFile(userFilePath);
        for (String line : userLines) {
            String uId = "";
            String pass = "";

            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
                pass = extractValue(line, "Password:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
                if (parts.length > 1) pass = parts[1].trim();
            }

            if (uId.equalsIgnoreCase(staff.getUserID())) {
                staff.setPassword(pass);
                break;
            }
        }
    }

    // Helper to extract a value following a specific label
    private String extractValue(String line, String label) {
        int startIndex = line.indexOf(label);
        if (startIndex == -1) {
            return "";
        }
        startIndex += label.length();

        int endIndex = line.indexOf(", ", startIndex);
        if (endIndex == -1) {
            endIndex = line.length();
        }

        return line.substring(startIndex, endIndex).trim();
    }
}
