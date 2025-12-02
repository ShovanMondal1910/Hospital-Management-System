package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Appointment Model - Manages patient appointments with doctors
 */
public class Appointment {
    private String appointmentId;
    private String patientId;
    private String patientName;
    private String phoneNumber;
    private String email;
    private String disease;
    private String doctorId;
    private String doctorName;
    private String appointmentDate;
    private String appointmentTime;
    private String status;  // Scheduled, Completed, Cancelled, No-Show
    private String reason;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public Appointment() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = "Scheduled";
    }
    
    // Constructor for normal patient appointments with disease, doctor, and notes
    public Appointment(String appointmentId, String patientName, String phoneNumber, 
                      String email, String disease, String doctorName, String appointmentDate, 
                      String appointmentTime, String notes) {
        this();
        this.appointmentId = appointmentId;
        this.patientId = "WALK-IN";
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.disease = disease;
        this.doctorId = "";
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = "";
        this.notes = notes;
    }
    
    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
    
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }
    
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    
    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { 
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // File I/O Format
    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
            appointmentId,
            patientId,
            patientName,
            phoneNumber != null ? phoneNumber : "",
            email != null ? email : "",
            disease != null ? disease : "",
            doctorId,
            doctorName,
            appointmentDate,
            appointmentTime,
            status,
            reason != null ? reason : "",
            notes != null ? notes : "",
            createdAt.format(formatter),
            updatedAt.format(formatter)
        );
    }
    
    public static Appointment fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 15) return null;
        
        Appointment appointment = new Appointment();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        
        appointment.appointmentId = parts[0];
        appointment.patientId = parts[1];
        appointment.patientName = parts[2];
        appointment.phoneNumber = parts[3].isEmpty() ? "" : parts[3];
        appointment.email = parts[4].isEmpty() ? "" : parts[4];
        appointment.disease = parts[5].isEmpty() ? "" : parts[5];
        appointment.doctorId = parts[6];
        appointment.doctorName = parts[7];
        appointment.appointmentDate = parts[8];
        appointment.appointmentTime = parts[9];
        appointment.status = parts[10];
        appointment.reason = parts[11].isEmpty() ? null : parts[11];
        appointment.notes = parts[12].isEmpty() ? null : parts[12];
        appointment.createdAt = LocalDateTime.parse(parts[13], formatter);
        appointment.updatedAt = LocalDateTime.parse(parts[14], formatter);
        
        return appointment;
    }
    
    @Override
    public String toString() {
        return String.format("Appointment %s - Patient: %s, Doctor: %s, Date: %s %s, Status: %s",
            appointmentId, patientName, doctorName, appointmentDate, appointmentTime, status);
    }
}
