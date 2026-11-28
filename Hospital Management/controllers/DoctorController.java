package controllers;

import models.Doctor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DoctorController {

    private String doctorFilePath = "Hospital Management/controllers/data/Doctors.txt";
    private String userFilePath = "Hospital Management/controllers/data/Users.txt";

    public DoctorController() {
        if (!new File("Hospital Management").exists()) {
            doctorFilePath = "controllers/data/Doctors.txt";
            userFilePath = "controllers/data/Users.txt";
        }
    }

    // Add a new Doctor record to Doctors.txt and Users.txt (Role: 4)
    public boolean addDoctor(Doctor doctor) {
        if (doctor == null) {
            return false;
        }

        // Store user authentication credentials in Users.txt (role = 4)
        boolean userSaved = FileIO.appendToFile(userFilePath, doctor.toStringUser());

        // Store doctor profile details in Doctors.txt
        boolean doctorSaved = FileIO.appendToFile(doctorFilePath, doctor.toStringDoctor());

        return userSaved && doctorSaved;
    }

    // Get Doctor by Doctor ID
    public Doctor getDoctorById(String doctorID) {
        if (doctorID == null || doctorID.trim().isEmpty()) {
            return null;
        }

        List<String> lines = FileIO.readFile(doctorFilePath);
        for (String line : lines) {
            Doctor doc = parseDoctorLine(line);
            if (doc != null && doc.getDoctorID().equalsIgnoreCase(doctorID.trim())) {
                attachPassword(doc);
                return doc;
            }
        }
        return null;
    }

    // Get all Doctors belonging to a specific department
    public List<Doctor> getDoctorsByDepartment(String department) {
        List<Doctor> list = new ArrayList<>();
        if (department == null || department.trim().isEmpty() || department.equalsIgnoreCase("All Departments")) {
            return getAllDoctors();
        }

        List<String> lines = FileIO.readFile(doctorFilePath);
        for (String line : lines) {
            Doctor doc = parseDoctorLine(line);
            if (doc != null && doc.getDepartment() != null && doc.getDepartment().equalsIgnoreCase(department.trim())) {
                list.add(doc);
            }
        }
        return list;
    }

    // Get all Doctor records
    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        List<String> lines = FileIO.readFile(doctorFilePath);

        for (String line : lines) {
            Doctor doc = parseDoctorLine(line);
            if (doc != null) {
                list.add(doc);
            }
        }
        return list;
    }

    // Update Doctor record in Doctors.txt and Users.txt
    public boolean updateDoctor(Doctor updatedDoctor) {
        if (updatedDoctor == null || updatedDoctor.getDoctorID() == null) {
            return false;
        }

        String targetId = updatedDoctor.getDoctorID().trim();

        // 1. Update Doctors.txt
        List<String> doctorLines = FileIO.readFile(doctorFilePath);
        boolean doctorFound = false;
        for (int i = 0; i < doctorLines.size(); i++) {
            Doctor doc = parseDoctorLine(doctorLines.get(i));
            if (doc != null && doc.getDoctorID().equalsIgnoreCase(targetId)) {
                doctorLines.set(i, updatedDoctor.toStringDoctor());
                doctorFound = true;
                break;
            }
        }

        // 2. Update Users.txt while preserving original password
        List<String> userLines = FileIO.readFile(userFilePath);
        boolean userFound = false;
        for (int i = 0; i < userLines.size(); i++) {
            String line = userLines.get(i);
            String uId = "";
            String existingPass = "";

            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
                existingPass = extractValue(line, "Password:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
                if (parts.length > 1) existingPass = parts[1].trim();
            }

            if (uId.equalsIgnoreCase(targetId)) {
                updatedDoctor.setPassword(existingPass);
                userLines.set(i, updatedDoctor.toStringUser());
                userFound = true;
                break;
            }
        }

        if (doctorFound && userFound) {
            return FileIO.writeFile(doctorFilePath, doctorLines) && FileIO.writeFile(userFilePath, userLines);
        }

        return false;
    }

    // Delete Doctor record from both Doctors.txt and Users.txt
    public boolean deleteDoctor(String doctorID) {
        if (doctorID == null || doctorID.trim().isEmpty()) {
            return false;
        }

        String targetId = doctorID.trim();

        // 1. Remove from Doctors.txt
        List<String> doctorLines = FileIO.readFile(doctorFilePath);
        boolean doctorFound = false;
        List<String> updatedDoctorLines = new ArrayList<>();
        for (String line : doctorLines) {
            Doctor d = parseDoctorLine(line);
            if (d != null && d.getDoctorID().equalsIgnoreCase(targetId)) {
                doctorFound = true;
            } else {
                updatedDoctorLines.add(line);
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

        if (doctorFound || userFound) {
            return FileIO.writeFile(doctorFilePath, updatedDoctorLines) && FileIO.writeFile(userFilePath, updatedUserLines);
        }

        return false;
    }

    // Parse Doctor line
    private Doctor parseDoctorLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        if (line.contains("Doctor ID:") || line.contains("User ID:")) {
            String docId = extractValue(line, "Doctor ID:");
            if (docId.isEmpty()) docId = extractValue(line, "User ID:");
            String name = extractValue(line, "Name:");
            String gender = extractValue(line, "Gender:");
            String email = extractValue(line, "Email:");
            String phone = extractValue(line, "Phone Number:");
            String dept = extractValue(line, "Department:");
            String room = extractValue(line, "Room Number:");
            String hours = extractValue(line, "Visiting Hours:");
            String feeStr = extractValue(line, "Consultation Fee:");
            double fee = 0;
            try {
                fee = Double.parseDouble(feeStr);
            } catch (NumberFormatException ignored) {
            }

            return new Doctor(docId, name, gender, email, phone, dept, room, hours, fee);
        } else {
            String[] parts = line.split(",");
            if (parts.length >= 9) {
                String docId = parts[0].trim();
                String name = parts[1].trim();
                String gender = parts[2].trim();
                String email = parts[3].trim();
                String phone = parts[4].trim();
                String dept = parts[5].trim();
                String room = parts[6].trim();
                String hours = parts[7].trim();
                double fee = 0;
                try {
                    fee = Double.parseDouble(parts[8].trim());
                } catch (NumberFormatException ignored) {
                }

                return new Doctor(docId, name, gender, email, phone, dept, room, hours, fee);
            }
        }
        return null;
    }

    private void attachPassword(Doctor doctor) {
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

            if (uId.equalsIgnoreCase(doctor.getDoctorID())) {
                doctor.setPassword(pass);
                break;
            }
        }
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
