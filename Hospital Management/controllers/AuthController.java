package controllers;

import models.User;
import java.io.File;
import java.util.List;

public class AuthController {

    private String userFilePath = "Hospital Management/controllers/data/Users.txt";

    public AuthController() {
        // Fallback for execution from inside the "Hospital Management" directory
        if (!new File("Hospital Management").exists()) {
            userFilePath = "controllers/data/Users.txt";
        }
    }

    /**
     * Authenticates a user against Users.txt.
     * Identifier can be either the User ID or the Email address.
     * 
     * @param identifier User ID or Email
     * @param password Raw password
     * @return User object on success, or null if credentials are invalid
     */
    public User login(String identifier, String password) {
        if (identifier == null || password == null) {
            return null;
        }

        String searchKey = identifier.trim();
        String passKey = password.trim();

        if (searchKey.isEmpty() || passKey.isEmpty()) {
            return null;
        }

        List<String> lines = FileIO.readFile(userFilePath);
        for (String line : lines) {
            User user = parseUserLine(line);
            if (user != null) {
                boolean idMatches = user.getUserID() != null && user.getUserID().equalsIgnoreCase(searchKey);
                boolean emailMatches = user.getEmail() != null && user.getEmail().equalsIgnoreCase(searchKey);

                if ((idMatches || emailMatches) && user.getPassword() != null && user.getPassword().equals(passKey)) {
                    return user;
                }
            }
        }

        return null;
    }

    /**
     * Updates password for a given User ID or Email.
     */
    public boolean changePassword(String identifier, String currentPassword, String newPassword) {
        if (identifier == null || currentPassword == null || newPassword == null) {
            return false;
        }

        String searchKey = identifier.trim();
        String currPass = currentPassword.trim();
        String newPass = newPassword.trim();

        if (searchKey.isEmpty() || currPass.isEmpty() || newPass.isEmpty()) {
            return false;
        }

        List<String> lines = FileIO.readFile(userFilePath);
        boolean updated = false;

        for (int i = 0; i < lines.size(); i++) {
            User user = parseUserLine(lines.get(i));
            if (user != null) {
                boolean idMatches = user.getUserID() != null && user.getUserID().equalsIgnoreCase(searchKey);
                boolean emailMatches = user.getEmail() != null && user.getEmail().equalsIgnoreCase(searchKey);

                if (idMatches || emailMatches) {
                    if (user.getPassword() != null && user.getPassword().equals(currPass)) {
                        user.setPassword(newPass);
                        lines.set(i, user.toStringUser());
                        updated = true;
                        break;
                    } else {
                        return false; // Current password mismatch
                    }
                }
            }
        }

        if (updated) {
            return FileIO.writeFile(userFilePath, lines);
        }
        return false;
    }

    /**
     * Parses a user record line supporting CSV and labeled formats.
     */
    private User parseUserLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        if (line.contains("User ID:")) {
            String uId = extractValue(line, "User ID:");
            String pass = extractValue(line, "Password:");
            String email = extractValue(line, "Email:");
            String roleStr = extractValue(line, "Role:");
            int role = 3;
            try {
                role = Integer.parseInt(roleStr);
            } catch (NumberFormatException ignored) {
            }
            return new User(uId, pass, email, role);
        } else {
            String[] parts = line.split(",");
            if (parts.length >= 4) {
                String uId = parts[0].trim();
                String pass = parts[1].trim();
                String email = parts[2].trim();
                int role = 3;
                try {
                    role = Integer.parseInt(parts[3].trim());
                } catch (NumberFormatException ignored) {
                }
                return new User(uId, pass, email, role);
            }
        }
        return null;
    }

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
