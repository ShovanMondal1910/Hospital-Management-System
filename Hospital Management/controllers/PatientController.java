package controllers;

import models.Patient;
import java.util.ArrayList;
import java.util.List;

/**
 * Patient Controller - Handles all patient-related operations
 * Provides CRUD operations and search functionality for patient management
 */
public class PatientController {
    private static final String PATIENT_FILE = "controllers/data/Patients.txt";

    public PatientController() {
    }
    
    /**
     * Generate a unique Patient ID in format P-XXXXX
     * @return String - Generated patient ID
     */
    public String generatePatientID() {
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            int maxID = 10000; // Starting ID (P-10000)
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
                        // Extract numeric part from patient ID (format: P-XXXXX)
                        String idStr = data[0].replaceAll("[^0-9]", "");
                        if (!idStr.isEmpty()) {
                            int currentID = Integer.parseInt(idStr);
                            if (currentID > maxID) {
                                maxID = currentID;
                            }
                        }
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }
            }
            
            // Generate next ID in format P-XXXXX (5 digits)
            return String.format("P-%05d", maxID + 1);
            
        } catch (Exception e) {
            // If file doesn't exist or error occurs, start with P-10000
            return "P-10000";
        }
    }
    
    /**
     * Check if Patient ID already exists
     * @param patientID - Patient ID to check
     * @return boolean - true if exists, false otherwise
     */
    public boolean isPatientIDExists(String patientID) {
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(patientID)) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * INSERT - Add a new patient
     * @param patient - Patient object to add
     * @return boolean - true if successful, false otherwise
     */
    public synchronized boolean insertPatient(Patient patient) {
        try {
            // Check if patient ID already exists
            if (isPatientIDExists(patient.getPatientId())) {
                System.err.println("Patient ID already exists: " + patient.getPatientId());
                return false;
            }

            String patientData = patient.toStringPatient();
            FileIO.appendToFile(PATIENT_FILE, patientData);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * SEARCH - Find patient by ID
     * @param patientID - Patient ID to search
     * @return Patient - Patient object if found, null otherwise
     */
    public Patient searchPatient(String patientID) {
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(patientID)) {
                    Patient patient = new Patient();
                    return patient.fromPatient(line);
                }
            }
            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * UPDATE - Update existing patient
     * @param patient - Patient object with updated information
     * @return boolean - true if successful, false otherwise
     */
    public boolean updatePatient(Patient patient) {
        try {
            List<String> patientLines = FileIO.readFile(PATIENT_FILE);
            boolean found = false;
            
            for (int i = 0; i < patientLines.size(); i++) {
                if (patientLines.get(i).trim().isEmpty()) continue;
                String[] data = patientLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(patient.getPatientId())) {
                    patientLines.set(i, patient.toStringPatient());
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(PATIENT_FILE, patientLines);
            }
            
            return found;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * DELETE - Remove patient by ID
     * @param patientID - Patient ID to delete
     * @return boolean - true if successful, false otherwise
     */
    public boolean deletePatient(String patientID) {
        try {
            List<String> patientLines = FileIO.readFile(PATIENT_FILE);
            boolean removed = false;
            
            for (int i = 0; i < patientLines.size(); i++) {
                if (patientLines.get(i).trim().isEmpty()) continue;
                String[] data = patientLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(patientID)) {
                    patientLines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(PATIENT_FILE, patientLines);
            }
            
            return removed;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all patients
     * @return List<Patient> - List of all patients
     */
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                Patient patient = new Patient();
                patients.add(patient.fromPatient(line));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Search patients by name (partial match)
     * @param name - Name to search (case-insensitive)
     * @return List<Patient> - List of matching patients
     */
    public List<Patient> searchPatientsByName(String name) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 1 && data[1].toLowerCase().contains(name.toLowerCase())) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Search patients by phone number
     * @param phoneNumber - Phone number to search
     * @return List<Patient> - List of matching patients
     */
    public List<Patient> searchPatientsByPhone(String phoneNumber) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 7 && data[7].contains(phoneNumber)) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Get patients by blood group
     * @param bloodGroup - Blood group to filter
     * @return List<Patient> - List of patients with specified blood group
     */
    public List<Patient> getPatientsByBloodGroup(String bloodGroup) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 4 && data[4].equalsIgnoreCase(bloodGroup)) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Get patients by gender
     * @param gender - Gender to filter
     * @return List<Patient> - List of patients with specified gender
     */
    public List<Patient> getPatientsByGender(String gender) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 3 && data[3].equalsIgnoreCase(gender)) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Get patients admitted on a specific date
     * @param admissionDate - Admission date to filter
     * @return List<Patient> - List of patients admitted on specified date
     */
    public List<Patient> getPatientsByAdmissionDate(String admissionDate) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 12 && data[12].equals(admissionDate)) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Get patients assigned to a specific room
     * @param roomNumber - Room number to filter
     * @return List<Patient> - List of patients in specified room
     */
    public List<Patient> getPatientsByRoom(String roomNumber) {
        List<Patient> patients = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(PATIENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 14 && data[14].equals(roomNumber)) {
                    Patient patient = new Patient();
                    patients.add(patient.fromPatient(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return patients;
    }

    /**
     * Get total number of patients
     * @return int - Total patient count
     */
    public int getTotalPatients() {
        return getAllPatients().size();
    }

    /**
     * Get patient statistics summary
     * @return String - Formatted statistics summary
     */
    public String getPatientStatistics() {
        List<Patient> allPatients = getAllPatients();
        int total = allPatients.size();
        
        int maleCount = 0;
        int femaleCount = 0;
        
        for (Patient patient : allPatients) {
            if (patient.getGender().equalsIgnoreCase("Male")) {
                maleCount++;
            } else if (patient.getGender().equalsIgnoreCase("Female")) {
                femaleCount++;
            }
        }
        
        StringBuilder stats = new StringBuilder();
        stats.append("=== PATIENT STATISTICS ===\n");
        stats.append(String.format("Total Patients: %d\n", total));
        stats.append(String.format("Male: %d (%.1f%%)\n", maleCount, total > 0 ? (maleCount * 100.0 / total) : 0));
        stats.append(String.format("Female: %d (%.1f%%)\n", femaleCount, total > 0 ? (femaleCount * 100.0 / total) : 0));
        
        return stats.toString();
    }
}
