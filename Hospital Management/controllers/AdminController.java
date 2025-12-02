package controllers;

import models.Admin;
import java.util.ArrayList;
import java.util.List;

public class AdminController {
    private static final String ADMIN_FILE = "controllers/data/Admins.txt";
    private static final String USER_FILE = "controllers/data/Users.txt";

    public AdminController() {
    }

    // INSERT - Add a new admin
    public boolean insertAdmin(Admin admin, String password) {
        try {
            if (searchAdmin(admin.getuserID()) != null) {
                return false;
            }

            String adminData = admin.getuserID() + "," +
                             admin.getName() + "," +
                             admin.getDateOfBirth() + "," +
                             admin.getGender() + "," +
                             admin.getBloodGroup() + "," +
                             admin.getNID() + "," +
                             admin.getEducation() + "," +
                             admin.getSpecialization() + "," +
                             admin.getAddress() + "," +
                             admin.getCounty() + "," +
                             admin.getPhoneNumber() + "," +
                             admin.getEmail() + "," +
                             admin.getFatherName() + "," +
                             admin.getFatherNID() + "," +
                             admin.getMotherName() + "," +
                             admin.getMotherNID() + "," +
                             admin.getMaritalStatus() + "," +
                             admin.getReligion() + "," +
                             admin.getJoinAs() + "," +
                             admin.getPhoto() + "," +
                             admin.getSignature();
            
            FileIO.appendToFile(ADMIN_FILE, adminData);

            String userData = admin.getuserID() + "," +
                            password + "," +
                            admin.getEmail() + "," +
                            "1";
            
            FileIO.appendToFile(USER_FILE, userData);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEARCH - Find admin by ID
    public Admin searchAdmin(String userID) {
        try {
            List<String> lines = FileIO.readFile(ADMIN_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    Admin admin = new Admin();
                    return admin.fromAdmin(line);
                }
            }
            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // UPDATE - Update existing admin
    public boolean updateAdmin(Admin admin) {
        try {
            List<String> adminLines = FileIO.readFile(ADMIN_FILE);
            boolean found = false;
            
            for (int i = 0; i < adminLines.size(); i++) {
                String[] data = adminLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(admin.getuserID())) {
                    String updatedData = admin.getuserID() + "," +
                                       admin.getName() + "," +
                                       admin.getDateOfBirth() + "," +
                                       admin.getGender() + "," +
                                       admin.getBloodGroup() + "," +
                                       admin.getNID() + "," +
                                       admin.getEducation() + "," +
                                       admin.getSpecialization() + "," +
                                       admin.getAddress() + "," +
                                       admin.getCounty() + "," +
                                       admin.getPhoneNumber() + "," +
                                       admin.getEmail() + "," +
                                       admin.getFatherName() + "," +
                                       admin.getFatherNID() + "," +
                                       admin.getMotherName() + "," +
                                       admin.getMotherNID() + "," +
                                       admin.getMaritalStatus() + "," +
                                       admin.getReligion() + "," +
                                       admin.getJoinAs() + "," +
                                       admin.getPhoto() + "," +
                                       admin.getSignature();
                    
                    adminLines.set(i, updatedData);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(ADMIN_FILE, adminLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(admin.getuserID())) {
                        String updatedUser = userData[0] + "," +
                                           userData[1] + "," +
                                           admin.getEmail() + "," +
                                           userData[3];
                        userLines.set(i, updatedUser);
                        break;
                    }
                }
                FileIO.writeFile(USER_FILE, userLines);
            }
            
            return found;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - Remove admin by ID
    public boolean deleteAdmin(String userID) {
        try {
            List<String> adminLines = FileIO.readFile(ADMIN_FILE);
            boolean removed = false;
            
            for (int i = 0; i < adminLines.size(); i++) {
                String[] data = adminLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    adminLines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(ADMIN_FILE, adminLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(userID)) {
                        userLines.remove(i);
                        break;
                    }
                }
                FileIO.writeFile(USER_FILE, userLines);
            }
            
            return removed;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all admins
    public List<Admin> getAllAdmins() {
        List<Admin> admins = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(ADMIN_FILE);
            
            for (String line : lines) {
                Admin admin = new Admin();
                admins.add(admin.fromAdmin(line));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return admins;
    }

    // Search admins by name (partial match)
    public List<Admin> searchAdminsByName(String name) {
        List<Admin> admins = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(ADMIN_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length > 1 && data[1].toLowerCase().contains(name.toLowerCase())) {
                    Admin admin = new Admin();
                    admins.add(admin.fromAdmin(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return admins;
    }
}
