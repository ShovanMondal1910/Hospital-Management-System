package controllers;

import models.Admin;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AdminController {

    private String adminFilePath = "Hospital Management/controllers/data/Admins.txt";
    private String userFilePath = "Hospital Management/controllers/data/Users.txt";

    public AdminController() {
        // Adjust paths if run from inside the "Hospital Management" directory
        if (!new File("Hospital Management").exists()) {
            adminFilePath = "controllers/data/Admins.txt";
            userFilePath = "controllers/data/Users.txt";
        }
    }

    public boolean addAdmin(Admin admin) {
        if (admin == null) {
            return false;
        }

        // Store user authentication data in Users.txt (format: userID, password, email, role)
        boolean userSaved = FileIO.appendToFile(userFilePath, admin.toStringUser());

        // Store admin profile data in Admins.txt (format: userID, name, gender, nid, address, phone, email, joinAs)
        boolean adminSaved = FileIO.appendToFile(adminFilePath, admin.toStringAdmin());

        return userSaved && adminSaved;
    }

    // Find and load Admin details by User ID
    public Admin getAdminById(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return null;
        }

        List<String> adminLines = FileIO.readFile(adminFilePath);
        for (String line : adminLines) {
            Admin admin = parseAdminLine(line);
            if (admin != null && admin.getUserID().equalsIgnoreCase(userID.trim())) {
                attachPassword(admin);
                return admin;
            }
        }
        return null;
    }

    // Get all Admin records from Admins.txt
    public List<Admin> getAllAdmins() {
        List<Admin> list = new ArrayList<>();
        List<String> adminLines = FileIO.readFile(adminFilePath);

        for (String line : adminLines) {
            Admin admin = parseAdminLine(line);
            if (admin != null) {
                list.add(admin);
            }
        }
        return list;
    }

    // Update existing Admin record in both Admins.txt and Users.txt
    // Preserves existing password in Users.txt (password cannot be changed here)
    public boolean updateAdmin(Admin updatedAdmin) {
        if (updatedAdmin == null || updatedAdmin.getUserID() == null) {
            return false;
        }

        String targetId = updatedAdmin.getUserID().trim();

        // 1. Update Admins.txt
        List<String> adminLines = FileIO.readFile(adminFilePath);
        boolean adminFound = false;
        for (int i = 0; i < adminLines.size(); i++) {
            Admin admin = parseAdminLine(adminLines.get(i));
            if (admin != null && admin.getUserID().equalsIgnoreCase(targetId)) {
                adminLines.set(i, updatedAdmin.toStringAdmin());
                adminFound = true;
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
                updatedAdmin.setPassword(existingPassword); // Retain original password
                userLines.set(i, updatedAdmin.toStringUser());
                userFound = true;
                break;
            }
        }

        if (adminFound && userFound) {
            return FileIO.writeFile(adminFilePath, adminLines) && FileIO.writeFile(userFilePath, userLines);
        }

        return false;
    }

    // Delete an Admin record from both Admins.txt and Users.txt
    public boolean deleteAdmin(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return false;
        }

        String targetId = userID.trim();

        // 1. Remove from Admins.txt
        List<String> adminLines = FileIO.readFile(adminFilePath);
        boolean adminFound = false;
        List<String> updatedAdminLines = new ArrayList<>();
        for (String line : adminLines) {
            Admin a = parseAdminLine(line);
            if (a != null && a.getUserID().equalsIgnoreCase(targetId)) {
                adminFound = true;
            } else {
                updatedAdminLines.add(line);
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

        if (adminFound || userFound) {
            boolean adminFileUpdated = FileIO.writeFile(adminFilePath, updatedAdminLines);
            boolean userFileUpdated = FileIO.writeFile(userFilePath, updatedUserLines);
            return adminFileUpdated && userFileUpdated;
        }

        return false;
    }

    // Parse a line from Admins.txt supporting commas inside Address
    private Admin parseAdminLine(String line) {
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
            return new Admin(userID, name, gender, nid, address, phone, email, joinAs);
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

                // All elements between index 4 and (length - 4) belong to Address (even if address contains commas)
                StringBuilder addressBuilder = new StringBuilder();
                for (int i = 4; i <= parts.length - 4; i++) {
                    if (addressBuilder.length() > 0) {
                        addressBuilder.append(", ");
                    }
                    addressBuilder.append(parts[i].trim());
                }
                String address = addressBuilder.toString();

                return new Admin(userID, name, gender, nid, address, phone, email, joinAs);
            }
        }
        return null;
    }

    // Attach password from Users.txt to an Admin object
    private void attachPassword(Admin admin) {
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

            if (uId.equalsIgnoreCase(admin.getUserID())) {
                admin.setPassword(pass);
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
