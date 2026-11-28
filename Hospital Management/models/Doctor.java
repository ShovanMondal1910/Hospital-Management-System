package models;

public class Doctor extends User {
    // Fields specific to Doctor (userID, email, password, and role=4 are inherited from User)
    private String name;
    private String gender;
    private String phoneNumber;
    private String department;
    private String roomNumber;
    private String visitingHours;
    private double consultationFee;

    // Default Constructor
    public Doctor() {
        super();
        this.role = 4;
    }

    // Parameterized Constructor
    public Doctor(String doctorID, String name, String gender, String email,
                  String phoneNumber, String department, String roomNumber,
                  String visitingHours, double consultationFee) {
        super(doctorID, "", email, 4);
        this.name = name;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.roomNumber = roomNumber;
        this.visitingHours = visitingHours;
        this.consultationFee = consultationFee;
    }

    // Doctor ID Alias
    public String getDoctorID() {
        return this.userID;
    }

    public void setDoctorID(String doctorID) {
        this.userID = doctorID;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getVisitingHours() {
        return visitingHours;
    }

    public void setVisitingHours(String visitingHours) {
        this.visitingHours = visitingHours;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    // Plain comma-separated serialization
    public String toStringDoctor() {
        return this.userID + ", " +
                this.name + ", " +
                this.gender + ", " +
                this.email + ", " +
                this.phoneNumber + ", " +
                this.department + ", " +
                this.roomNumber + ", " +
                this.visitingHours + ", " +
                this.consultationFee;
    }

    @Override
    public String toString() {
        return toStringDoctor();
    }
}
