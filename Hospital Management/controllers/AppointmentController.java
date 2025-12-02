package controllers;

import models.Appointment;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Appointment Controller - Handles all appointment operations
 */
public class AppointmentController {
    private static final String APPOINTMENT_FILE = "controllers/data/Appointments.txt";
    
    public AppointmentController() {
    }
    
    /**
     * Generate unique Appointment ID in format APT-XXXXX
     */
    public String generateAppointmentID() {
        try {
            List<String> lines = FileIO.readFile(APPOINTMENT_FILE);
            int maxID = 10000;
            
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
            
            return String.format("APT-%05d", maxID + 1);
            
        } catch (Exception e) {
            return "APT-10000";
        }
    }
    
    /**
     * Add new appointment
     */
    public synchronized boolean addAppointment(Appointment appointment) {
        try {
            String appointmentData = appointment.toFileString();
            FileIO.appendToFile(APPOINTMENT_FILE, appointmentData);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get appointment by ID
     */
    public Appointment getAppointmentById(String appointmentId) {
        try {
            List<String> lines = FileIO.readFile(APPOINTMENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(appointmentId)) {
                    return Appointment.fromFileString(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Update appointment
     */
    public boolean updateAppointment(Appointment appointment) {
        try {
            List<String> lines = FileIO.readFile(APPOINTMENT_FILE);
            boolean found = false;
            
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).trim().isEmpty()) continue;
                String[] data = lines.get(i).split(",");
                if (data.length > 0 && data[0].equals(appointment.getAppointmentId())) {
                    lines.set(i, appointment.toFileString());
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(APPOINTMENT_FILE, lines);
            }
            
            return found;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete appointment
     */
    public boolean deleteAppointment(String appointmentId) {
        try {
            List<String> lines = FileIO.readFile(APPOINTMENT_FILE);
            boolean removed = false;
            
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).trim().isEmpty()) continue;
                String[] data = lines.get(i).split(",");
                if (data.length > 0 && data[0].equals(appointmentId)) {
                    lines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(APPOINTMENT_FILE, lines);
            }
            
            return removed;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get all appointments
     */
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(APPOINTMENT_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                Appointment appointment = Appointment.fromFileString(line);
                if (appointment != null) {
                    appointments.add(appointment);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return appointments;
    }
    
    /**
     * Get appointments by patient ID
     */
    public List<Appointment> getAppointmentsByPatient(String patientId) {
        return getAllAppointments().stream()
            .filter(apt -> apt.getPatientId().equals(patientId))
            .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by doctor ID
     */
    public List<Appointment> getAppointmentsByDoctor(String doctorId) {
        return getAllAppointments().stream()
            .filter(apt -> apt.getDoctorId().equals(doctorId))
            .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by date
     */
    public List<Appointment> getAppointmentsByDate(String date) {
        return getAllAppointments().stream()
            .filter(apt -> apt.getAppointmentDate().equals(date))
            .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by status
     */
    public List<Appointment> getAppointmentsByStatus(String status) {
        return getAllAppointments().stream()
            .filter(apt -> apt.getStatus().equals(status))
            .collect(Collectors.toList());
    }
    
    /**
     * Search appointments by patient or doctor name
     */
    public List<Appointment> searchAppointments(String searchText) {
        String search = searchText.toLowerCase();
        return getAllAppointments().stream()
            .filter(apt -> apt.getPatientName().toLowerCase().contains(search) ||
                          apt.getDoctorName().toLowerCase().contains(search) ||
                          apt.getAppointmentId().toLowerCase().contains(search))
            .collect(Collectors.toList());
    }
    
    /**
     * Get appointment statistics
     */
    public String getAppointmentStatistics() {
        List<Appointment> all = getAllAppointments();
        int total = all.size();
        int scheduled = (int) all.stream().filter(a -> a.getStatus().equals("Scheduled")).count();
        int completed = (int) all.stream().filter(a -> a.getStatus().equals("Completed")).count();
        int cancelled = (int) all.stream().filter(a -> a.getStatus().equals("Cancelled")).count();
        
        StringBuilder stats = new StringBuilder();
        stats.append("=== APPOINTMENT STATISTICS ===\n");
        stats.append(String.format("Total: %d\n", total));
        stats.append(String.format("Scheduled: %d\n", scheduled));
        stats.append(String.format("Completed: %d\n", completed));
        stats.append(String.format("Cancelled: %d\n", cancelled));
        
        return stats.toString();
    }
}
