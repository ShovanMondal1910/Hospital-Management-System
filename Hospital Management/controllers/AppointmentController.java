package controllers;

import models.Appointment;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AppointmentController {

    private String appointmentFilePath = "Hospital Management/controllers/data/Appointments.txt";

    public AppointmentController() {
        if (!new File("Hospital Management").exists()) {
            appointmentFilePath = "controllers/data/Appointments.txt";
        }
    }

    // Book a new appointment
    public boolean bookAppointment(Appointment appointment) {
        if (appointment == null) {
            return false;
        }
        return FileIO.appendToFile(appointmentFilePath, appointment.toStringAppointment());
    }

    // Get appointment by Appointment ID
    public Appointment getAppointmentById(String appointmentID) {
        if (appointmentID == null || appointmentID.trim().isEmpty()) {
            return null;
        }

        List<String> lines = FileIO.readFile(appointmentFilePath);
        for (String line : lines) {
            Appointment apt = parseAppointmentLine(line);
            if (apt != null && apt.getAppointmentID().equalsIgnoreCase(appointmentID.trim())) {
                return apt;
            }
        }
        return null;
    }

    // Get all appointments for a specific patient
    public List<Appointment> getAppointmentsByPatientId(String patientID) {
        List<Appointment> list = new ArrayList<>();
        if (patientID == null || patientID.trim().isEmpty()) {
            return list;
        }

        List<String> lines = FileIO.readFile(appointmentFilePath);
        for (String line : lines) {
            Appointment apt = parseAppointmentLine(line);
            if (apt != null && apt.getPatientID().equalsIgnoreCase(patientID.trim())) {
                list.add(apt);
            }
        }
        return list;
    }

    // Get all appointments filtered by Status (Pending, Completed, Cancelled)
    public List<Appointment> getAppointmentsByStatus(String status) {
        if (status == null || status.trim().isEmpty() || status.equalsIgnoreCase("All Statuses")) {
            return getAllAppointments();
        }

        List<Appointment> list = new ArrayList<>();
        List<String> lines = FileIO.readFile(appointmentFilePath);
        for (String line : lines) {
            Appointment apt = parseAppointmentLine(line);
            if (apt != null && apt.getStatus() != null && apt.getStatus().equalsIgnoreCase(status.trim())) {
                list.add(apt);
            }
        }
        return list;
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        List<String> lines = FileIO.readFile(appointmentFilePath);
        for (String line : lines) {
            Appointment apt = parseAppointmentLine(line);
            if (apt != null) {
                list.add(apt);
            }
        }
        return list;
    }

    // Update existing appointment
    public boolean updateAppointment(Appointment updated) {
        if (updated == null || updated.getAppointmentID() == null) {
            return false;
        }

        String targetId = updated.getAppointmentID().trim();
        List<String> lines = FileIO.readFile(appointmentFilePath);
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            Appointment apt = parseAppointmentLine(lines.get(i));
            if (apt != null && apt.getAppointmentID().equalsIgnoreCase(targetId)) {
                lines.set(i, updated.toStringAppointment());
                found = true;
                break;
            }
        }

        if (found) {
            return FileIO.writeFile(appointmentFilePath, lines);
        }
        return false;
    }

    // Reschedule appointment (Change Date & TimeSlot, keeps status as Pending)
    public boolean rescheduleAppointment(String appointmentID, String newDate, String newTimeSlot) {
        Appointment apt = getAppointmentById(appointmentID);
        if (apt != null) {
            apt.setDate(newDate.trim());
            apt.setTimeSlot(newTimeSlot.trim());
            apt.setStatus("Pending");
            return updateAppointment(apt);
        }
        return false;
    }

    // Cancel appointment (Changes status to "Cancelled")
    public boolean cancelAppointment(String appointmentID) {
        Appointment apt = getAppointmentById(appointmentID);
        if (apt != null) {
            apt.setStatus("Cancelled");
            return updateAppointment(apt);
        }
        return false;
    }

    // Mark appointment as Completed
    public boolean completeAppointment(String appointmentID) {
        Appointment apt = getAppointmentById(appointmentID);
        if (apt != null) {
            apt.setStatus("Completed");
            return updateAppointment(apt);
        }
        return false;
    }

    // Permanently delete appointment
    public boolean deleteAppointment(String appointmentID) {
        if (appointmentID == null || appointmentID.trim().isEmpty()) {
            return false;
        }

        String targetId = appointmentID.trim();
        List<String> lines = FileIO.readFile(appointmentFilePath);
        boolean found = false;
        List<String> updated = new ArrayList<>();

        for (String line : lines) {
            Appointment apt = parseAppointmentLine(line);
            if (apt != null && apt.getAppointmentID().equalsIgnoreCase(targetId)) {
                found = true;
            } else {
                updated.add(line);
            }
        }

        if (found) {
            return FileIO.writeFile(appointmentFilePath, updated);
        }
        return false;
    }

    // Parse appointment line from CSV
    private Appointment parseAppointmentLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        String[] parts = line.split(",");
        if (parts.length >= 8) {
            String aptId = parts[0].trim();
            String patientId = parts[1].trim();
            String docId = parts[2].trim();
            String docName = parts[3].trim();
            String dept = parts[4].trim();
            String date = parts[5].trim();
            String time = parts[6].trim();
            String status = parts[7].trim();

            return new Appointment(aptId, patientId, docId, docName, dept, date, time, status);
        }
        return null;
    }
}
