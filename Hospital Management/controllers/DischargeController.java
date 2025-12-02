package controllers;

import models.Discharge;
import java.util.ArrayList;
import java.util.List;

/**
 * Discharge Controller - Handles all discharge operations
 */
public class DischargeController {
    private static final String DISCHARGE_FILE = "controllers/data/Discharges.txt";
    
    public DischargeController() {
    }
    
    /**
     * Generate unique Discharge ID in format DIS-XXXXX
     */
    public String generateDischargeID() {
        try {
            List<String> lines = FileIO.readFile(DISCHARGE_FILE);
            int maxID = 50000;
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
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
            
            return String.format("DIS-%05d", maxID + 1);
            
        } catch (Exception e) {
            return "DIS-50000";
        }
    }
    
    /**
     * Add new discharge record
     */
    public synchronized boolean addDischarge(Discharge discharge) {
        try {
            String dischargeData = discharge.toFileString();
            FileIO.appendToFile(DISCHARGE_FILE, dischargeData);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get discharge by ID
     */
    public Discharge getDischargeById(String dischargeId) {
        try {
            List<String> lines = FileIO.readFile(DISCHARGE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(dischargeId)) {
                    return Discharge.fromFileString(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Get all discharges
     */
    public List<Discharge> getAllDischarges() {
        List<Discharge> discharges = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(DISCHARGE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                Discharge discharge = Discharge.fromFileString(line);
                if (discharge != null) {
                    discharges.add(discharge);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return discharges;
    }
    
    /**
     * Get discharges by patient ID
     */
    public List<Discharge> getDischargesByPatient(String patientId) {
        List<Discharge> discharges = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(DISCHARGE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 1 && data[1].equals(patientId)) {
                    Discharge discharge = Discharge.fromFileString(line);
                    if (discharge != null) {
                        discharges.add(discharge);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return discharges;
    }
    
    /**
     * Search discharges
     */
    public List<Discharge> searchDischarges(String searchText) {
        List<Discharge> discharges = new ArrayList<>();
        String search = searchText.toLowerCase();
        
        try {
            List<String> lines = FileIO.readFile(DISCHARGE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                if (line.toLowerCase().contains(search)) {
                    Discharge discharge = Discharge.fromFileString(line);
                    if (discharge != null) {
                        discharges.add(discharge);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return discharges;
    }
}
