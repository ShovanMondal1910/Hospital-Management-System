package controllers;

import models.Doctor;
import java.util.ArrayList;
import java.util.List;

public class DoctorController {
    private static final String DOCTOR_FILE = "controllers/data/Doctors.txt";
    private static final String USER_FILE = "controllers/data/Users.txt";

    public DoctorController() {
    }
    
    // Generate a unique Doctor ID in format D-XXXXX
    public String generateDoctorID() {
        try {
            List<String> lines = FileIO.readFile(DOCTOR_FILE);
            int maxID = 20000; // Starting ID (D-20000)
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
                        // Extract numeric part from doctor ID (format: D-XXXXX)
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
            
            // Generate next ID in format D-XXXXX (5 digits)
            return String.format("D-%05d", maxID + 1);
            
        } catch (Exception e) {
            // If file doesn't exist or error occurs, start with D-20000
            return "D-20000";
        }
    }
    
    // Check if Doctor ID already exists
    public boolean isDoctorIDExists(String doctorID) {
        try {
            List<String> lines = FileIO.readFile(DOCTOR_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(doctorID)) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            return false;
        }
    }

    // INSERT - Add a new doctor
    public synchronized boolean insertDoctor(Doctor doctor, String password) {
        try {
            // Check if doctor ID already exists
            if (isDoctorIDExists(doctor.getuserID())) {
                System.err.println("Doctor ID already exists: " + doctor.getuserID());
                return false;
            }

            String doctorData = doctor.getuserID() + "," +
                                doctor.getName() + "," +
                                doctor.getDateOfBirth() + "," +
                                doctor.getGender() + "," +
                                doctor.getBloodGroup() + "," +
                                doctor.getNID() + "," +
                                doctor.getEducation() + "," +
                                doctor.getSpecialization() + "," +
                                doctor.getAddress() + "," +
                                doctor.getCounty() + "," +
                                doctor.getPhoneNumber() + "," +
                                doctor.getEmail() + "," +
                                doctor.getFatherName() + "," +
                                doctor.getFatherNID() + "," +
                                doctor.getMotherName() + "," +
                                doctor.getMotherNID() + "," +
                                doctor.getMaritalStatus() + "," +
                                doctor.getReligion() + "," +
                                doctor.getJoinAs() + "," +
                                doctor.getPhoto() + "," +
                                doctor.getSignature();
            
            FileIO.appendToFile(DOCTOR_FILE, doctorData);

            String userData = doctor.getuserID() + "," +
                            password + "," +
                            doctor.getEmail() + "," +
                            "3";
            
            FileIO.appendToFile(USER_FILE, userData);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEARCH - Find doctor by ID
    public Doctor searchDoctor(String userID) {
        try {
            List<String> lines = FileIO.readFile(DOCTOR_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    Doctor doctor = new Doctor();
                    return doctor.fromDoctor(line);
                }
            }
            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // UPDATE - Update existing doctor
    public boolean updateDoctor(Doctor doctor) {
        try {
            List<String> doctorLines = FileIO.readFile(DOCTOR_FILE);
            boolean found = false;
            
            for (int i = 0; i < doctorLines.size(); i++) {
                String[] data = doctorLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(doctor.getuserID())) {
                    String updatedData = doctor.getuserID() + "," +
                                       doctor.getName() + "," +
                                       doctor.getDateOfBirth() + "," +
                                       doctor.getGender() + "," +
                                       doctor.getBloodGroup() + "," +
                                       doctor.getNID() + "," +
                                       doctor.getEducation() + "," +
                                       doctor.getSpecialization() + "," +
                                       doctor.getAddress() + "," +
                                       doctor.getCounty() + "," +
                                       doctor.getPhoneNumber() + "," +
                                       doctor.getEmail() + "," +
                                       doctor.getFatherName() + "," +
                                       doctor.getFatherNID() + "," +
                                       doctor.getMotherName() + "," +
                                       doctor.getMotherNID() + "," +
                                       doctor.getMaritalStatus() + "," +
                                       doctor.getReligion() + "," +
                                       doctor.getJoinAs() + "," +
                                       doctor.getPhoto() + "," +
                                       doctor.getSignature();
                    
                    doctorLines.set(i, updatedData);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(DOCTOR_FILE, doctorLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(doctor.getuserID())) {
                        String updatedUser = userData[0] + "," +
                                           userData[1] + "," +
                                           doctor.getEmail() + "," +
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

    // DELETE - Remove doctor by ID
    public boolean deleteDoctor(String userID) {
        try {
            List<String> doctorLines = FileIO.readFile(DOCTOR_FILE);
            boolean removed = false;
            
            for (int i = 0; i < doctorLines.size(); i++) {
                String[] data = doctorLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    doctorLines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(DOCTOR_FILE, doctorLines);
                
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

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(DOCTOR_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                Doctor doctor = new Doctor();
                doctors.add(doctor.fromDoctor(line));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return doctors;
    }

    // Search doctors by name (partial match)
    public List<Doctor> searchDoctorsByName(String name) {
        List<Doctor> doctors = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(DOCTOR_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 1 && data[1].toLowerCase().contains(name.toLowerCase())) {
                    Doctor doctor = new Doctor();
                    doctors.add(doctor.fromDoctor(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return doctors;
    }
}
