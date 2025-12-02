package controllers;

import java.util.List;

/**
 * Password Controller - Handles password change operations
 */
public class PasswordController {
    private static final String USER_FILE = "controllers/data/Users.txt";
    
    /**
     * Get user data by user ID
     * Returns: [userID, password, email, userType]
     */
    public String[] getUserData(String userId) {
        try {
            List<String> lines = FileIO.readFile(USER_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length >= 4 && data[0].equals(userId)) {
                    return data;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Change password for a user
     */
    public boolean changePassword(String userId, String newPassword) {
        try {
            List<String> userLines = FileIO.readFile(USER_FILE);
            boolean found = false;
            
            for (int i = 0; i < userLines.size(); i++) {
                String[] data = userLines.get(i).split(",");
                if (data.length >= 4 && data[0].equals(userId)) {
                    // Update password (index 1)
                    String updatedLine = data[0] + "," + newPassword + "," + data[2] + "," + data[3];
                    userLines.set(i, updatedLine);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                return FileIO.writeFile(USER_FILE, userLines);
            }
            
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Verify current password
     */
    public boolean verifyPassword(String userId, String password) {
        String[] userData = getUserData(userId);
        if (userData != null && userData.length >= 2) {
            return userData[1].equals(password);
        }
        return false;
    }
}
