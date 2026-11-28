package models;

public class Room {
    private String roomID;
    private String roomType;     // General Ward, Single Cabin, Deluxe Cabin, ICU, CCU
    private String status;       // Available, Occupied, Maintenance
    private String patientID;    // None if Available/Maintenance
    private String patientName;  // None if Available/Maintenance
    private double dailyCharge;  // Cost per day in BDT
    private String admissionDate;// YYYY-MM-DD or N/A

    public Room() {
        this.status = "Available";
        this.patientID = "None";
        this.patientName = "None";
        this.admissionDate = "N/A";
    }

    public Room(String roomID, String roomType, String status, String patientID,
                String patientName, double dailyCharge, String admissionDate) {
        this.roomID = roomID;
        this.roomType = roomType;
        this.status = (status == null || status.trim().isEmpty()) ? "Available" : status.trim();
        this.patientID = (patientID == null || patientID.trim().isEmpty()) ? "None" : patientID.trim();
        this.patientName = (patientName == null || patientName.trim().isEmpty()) ? "None" : patientName.trim();
        this.dailyCharge = dailyCharge;
        this.admissionDate = (admissionDate == null || admissionDate.trim().isEmpty()) ? "N/A" : admissionDate.trim();
    }

    // Getters and Setters
    public String getRoomID() {
        return roomID;
    }

    public void setRoomID(String roomID) {
        this.roomID = roomID;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public double getDailyCharge() {
        return dailyCharge;
    }

    public void setDailyCharge(double dailyCharge) {
        this.dailyCharge = dailyCharge;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    // Comma-separated CSV representation
    public String toStringRoom() {
        return this.roomID + ", " +
                this.roomType + ", " +
                this.status + ", " +
                this.patientID + ", " +
                this.patientName + ", " +
                this.dailyCharge + ", " +
                this.admissionDate;
    }

    @Override
    public String toString() {
        return toStringRoom();
    }
}
