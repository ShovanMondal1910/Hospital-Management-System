package controllers;

import models.Nurse;
import java.util.ArrayList;
import java.util.List;

public class NurseController {
    private static final String NURSE_FILE = "controllers/data/Nurses.txt";
    private static final String USER_FILE = "controllers/data/Users.txt";

    public NurseController() {
    }
    
    // Generate a unique Nurse ID in format N-XXXXX
    public String generateNurseID() {
        try {
            List<String> lines = FileIO.readFile(NURSE_FILE);
            int maxID = 30000; // Starting ID (N-30000)
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
                        // Extract numeric part from nurse ID (format: N-XXXXX)
                        String idStr = data[0].replaceAll("[^0-9]", "");
                        if (!idStr.isEmpty()) {
                            int currentID = Integer.parseInt(idStr);
                            if (currentID > maxID) {
                                maxID = currentID;
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Skip if ID format is not numeric
                        continue;
                    }
                }
            }
            
            // Generate next ID in format N-XXXXX (5 digits)
            return String.format("N-%05d", maxID + 1);
            
        } catch (Exception e) {
            // If file doesn't exist or error occurs, start with N-30000
            return "N-30000";
        }
    }
    
    // Check if Nurse ID already exists
    public boolean isNurseIDExists(String nurseID) {
        try {
            List<String> lines = FileIO.readFile(NURSE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(nurseID)) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            return false;
        }
    }

    // INSERT - Add a new nurse
    public synchronized boolean insertNurse(Nurse nurse, String password) {
        try {
            // Check if nurse ID already exists
            if (isNurseIDExists(nurse.getuserID())) {
                System.err.println("Nurse ID already exists: " + nurse.getuserID());
                return false;
            }

            String nurseData = nurse.getuserID() + "," +
                                nurse.getName() + "," +
                                nurse.getDateOfBirth() + "," +
                                nurse.getGender() + "," +
                                nurse.getBloodGroup() + "," +
                                nurse.getNID() + "," +
                                nurse.getEducation() + "," +
                                nurse.getSpecialization() + "," +
                                nurse.getAddress() + "," +
                                nurse.getCounty() + "," +
                                nurse.getPhoneNumber() + "," +
                                nurse.getEmail() + "," +
                                nurse.getFatherName() + "," +
                                nurse.getFatherNID() + "," +
                                nurse.getMotherName() + "," +
                                nurse.getMotherNID() + "," +
                                nurse.getMaritalStatus() + "," +
                                nurse.getReligion() + "," +
                                nurse.getJoinAs() + "," +
                                nurse.getPhoto() + "," +
                                nurse.getSignature();
            
            FileIO.appendToFile(NURSE_FILE, nurseData);

            String userData = nurse.getuserID() + "," +
                            password + "," +
                            nurse.getEmail() + "," +
                            "4";
            
            FileIO.appendToFile(USER_FILE, userData);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEARCH - Find nurse by ID
    public Nurse searchNurse(String userID) {
        try {
            List<String> lines = FileIO.readFile(NURSE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    Nurse nurse = new Nurse();
                    return nurse.fromNurse(line);
                }
            }
            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // UPDATE - Update existing nurse
    public boolean updateNurse(Nurse nurse) {
        try {
            List<String> nurseLines = FileIO.readFile(NURSE_FILE);
            boolean found = false;
            
            for (int i = 0; i < nurseLines.size(); i++) {
                String[] data = nurseLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(nurse.getuserID())) {
                    String updatedData = nurse.getuserID() + "," +
                                       nurse.getName() + "," +
                                       nurse.getDateOfBirth() + "," +
                                       nurse.getGender() + "," +
                                       nurse.getBloodGroup() + "," +
                                       nurse.getNID() + "," +
                                       nurse.getEducation() + "," +
                                       nurse.getSpecialization() + "," +
                                       nurse.getAddress() + "," +
                                       nurse.getCounty() + "," +
                                       nurse.getPhoneNumber() + "," +
                                       nurse.getEmail() + "," +
                                       nurse.getFatherName() + "," +
                                       nurse.getFatherNID() + "," +
                                       nurse.getMotherName() + "," +
                                       nurse.getMotherNID() + "," +
                                       nurse.getMaritalStatus() + "," +
                                       nurse.getReligion() + "," +
                                       nurse.getJoinAs() + "," +
                                       nurse.getPhoto() + "," +
                                       nurse.getSignature();
                    
                    nurseLines.set(i, updatedData);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(NURSE_FILE, nurseLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(nurse.getuserID())) {
                        String updatedUser = userData[0] + "," +
                                           userData[1] + "," +
                                           nurse.getEmail() + "," +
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

    // DELETE - Remove nurse by ID
    public boolean deleteNurse(String userID) {
        try {
            List<String> nurseLines = FileIO.readFile(NURSE_FILE);
            boolean removed = false;
            
            for (int i = 0; i < nurseLines.size(); i++) {
                String[] data = nurseLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    nurseLines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(NURSE_FILE, nurseLines);
                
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

    // Get all nurses
    public List<Nurse> getAllNurses() {
        List<Nurse> nurses = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(NURSE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                Nurse nurse = new Nurse();
                nurses.add(nurse.fromNurse(line));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return nurses;
    }

    // Search nurses by name (partial match)
    public List<Nurse> searchNursesByName(String name) {
        List<Nurse> nurses = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(NURSE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 1 && data[1].toLowerCase().contains(name.toLowerCase())) {
                    Nurse nurse = new Nurse();
                    nurses.add(nurse.fromNurse(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return nurses;
    }
}
