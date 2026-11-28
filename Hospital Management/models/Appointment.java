package models;

public class Appointment {
    private String appointmentID;
    private String patientID;
    private String doctorID;
    private String doctorName;
    private String department;
    private String date;
    private String timeSlot;
    private String status; // Pending, Completed, Cancelled

    public Appointment() {
        this.status = "Pending";
    }

    public Appointment(String appointmentID, String patientID, String doctorID,
                       String doctorName, String department, String date,
                       String timeSlot, String status) {
        this.appointmentID = appointmentID;
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.doctorName = doctorName;
        this.department = department;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = (status == null || status.trim().isEmpty()) ? "Pending" : status.trim();
    }

    // Getters and Setters
    public String getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(String appointmentID) {
        this.appointmentID = appointmentID;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(String doctorID) {
        this.doctorID = doctorID;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Serialization for plain CSV storage
    public String toStringAppointment() {
        return this.appointmentID + ", " +
                this.patientID + ", " +
                this.doctorID + ", " +
                this.doctorName + ", " +
                this.department + ", " +
                this.date + ", " +
                this.timeSlot + ", " +
                this.status;
    }

    @Override
    public String toString() {
        return toStringAppointment();
    }
}
