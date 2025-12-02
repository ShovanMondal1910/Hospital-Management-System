package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Discharge Model - Manages patient discharge records
 */
public class Discharge {
    private String dischargeId;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private String admissionDate;
    private String dischargeDate;
    private String dischargeTime;
    private String diagnosis;
    private String treatment;
    private String dischargeInstructions;
    private String followUpDate;
    private String dischargedBy;
    private String status;
    private LocalDateTime createdAt;
    
    public Discharge() {
        this.createdAt = LocalDateTime.now();
        this.status = "Discharged";
    }
    
    public Discharge(String dischargeId, String patientId, String patientName, 
                    String doctorId, String doctorName, String admissionDate,
                    String dischargeDate, String dischargeTime, String diagnosis,
                    String treatment, String dischargeInstructions, String followUpDate,
                    String dischargedBy) {
        this();
        this.dischargeId = dischargeId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.dischargeTime = dischargeTime;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.dischargeInstructions = dischargeInstructions;
        this.followUpDate = followUpDate;
        this.dischargedBy = dischargedBy;
    }
    
    // Getters and Setters
    public String getDischargeId() { return dischargeId; }
    public void setDischargeId(String dischargeId) { this.dischargeId = dischargeId; }
    
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }
    
    public String getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(String dischargeDate) { this.dischargeDate = dischargeDate; }
    
    public String getDischargeTime() { return dischargeTime; }
    public void setDischargeTime(String dischargeTime) { this.dischargeTime = dischargeTime; }
    
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    
    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
    
    public String getDischargeInstructions() { return dischargeInstructions; }
    public void setDischargeInstructions(String dischargeInstructions) { 
        this.dischargeInstructions = dischargeInstructions; 
    }
    
    public String getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(String followUpDate) { this.followUpDate = followUpDate; }
    
    public String getDischargedBy() { return dischargedBy; }
    public void setDischargedBy(String dischargedBy) { this.dischargedBy = dischargedBy; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // File I/O Format
    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
            dischargeId,
            patientId,
            patientName,
            doctorId,
            doctorName,
            admissionDate,
            dischargeDate,
            dischargeTime,
            diagnosis != null ? diagnosis : "",
            treatment != null ? treatment : "",
            dischargeInstructions != null ? dischargeInstructions : "",
            followUpDate != null ? followUpDate : "",
            dischargedBy,
            status,
            createdAt.format(formatter)
        );
    }
    
    public static Discharge fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 15) return null;
        
        Discharge discharge = new Discharge();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        
        discharge.dischargeId = parts[0];
        discharge.patientId = parts[1];
        discharge.patientName = parts[2];
        discharge.doctorId = parts[3];
        discharge.doctorName = parts[4];
        discharge.admissionDate = parts[5];
        discharge.dischargeDate = parts[6];
        discharge.dischargeTime = parts[7];
        discharge.diagnosis = parts[8].isEmpty() ? null : parts[8];
        discharge.treatment = parts[9].isEmpty() ? null : parts[9];
        discharge.dischargeInstructions = parts[10].isEmpty() ? null : parts[10];
        discharge.followUpDate = parts[11].isEmpty() ? null : parts[11];
        discharge.dischargedBy = parts[12];
        discharge.status = parts[13];
        discharge.createdAt = LocalDateTime.parse(parts[14], formatter);
        
        return discharge;
    }
    
    @Override
    public String toString() {
        return String.format("Discharge %s - Patient: %s, Date: %s, Doctor: %s",
            dischargeId, patientName, dischargeDate, doctorName);
    }
}
