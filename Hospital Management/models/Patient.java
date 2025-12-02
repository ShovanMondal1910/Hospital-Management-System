package models;
public class Patient {
    private String patientId;
    private String name;
    private String DOB;
    private String gender;
    private String bloodGroup;
    private String address;
    private String County;
    private String phoneNumber;
    private String email;
    private String emergencyContactName;
    private String emergencyContactRelation;
    private String emergencyContactPhone;
    private String AdmissionDate;
    private String assignedDate;
    private String roomWardNumber;
    private String BedNumber;
    private String insuranceProvider;
    private String policyNumber;

    public Patient() 
    {

    }
    public Patient(String patientId, String name, String DOB, String gender, String bloodGroup, String address, String County,
                   String phoneNumber, String email, String emergencyContactName, String emergencyContactRelation,
                   String emergencyContactPhone, String AdmissionDate, String assignedDate, String roomWardNumber,
                   String BedNumber, String insuranceProvider, String policyNumber) {

        this.patientId = patientId;
        this.name = name;
        this.DOB = DOB;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.County = County;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactRelation = emergencyContactRelation;
        this.emergencyContactPhone = emergencyContactPhone;
        this.AdmissionDate = AdmissionDate;
        this.assignedDate = assignedDate;
        this.roomWardNumber = roomWardNumber;
        this.BedNumber = BedNumber;
        this.insuranceProvider = insuranceProvider;
        this.policyNumber = policyNumber;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCounty() {
        return County;
    }

    public void setCounty(String County) {
        this.County = County;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactRelation() {
        return emergencyContactRelation;
    }

    public void setEmergencyContactRelation(String emergencyContactRelation) {
        this.emergencyContactRelation = emergencyContactRelation;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    public String getAdmissionDate() {
        return AdmissionDate;
    }

    public void setAdmissionDate(String AdmissionDate) {
        this.AdmissionDate = AdmissionDate;
    }

    public String getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(String assignedDate) {
        this.assignedDate = assignedDate;
    }

    public String getRoomWardNumber() {
        return roomWardNumber;
    }

    public void setRoomWardNumber(String roomWardNumber) {
        this.roomWardNumber = roomWardNumber;
    }

    public String getBedNumber() {
        return BedNumber;
    }

    public void setBedNumber(String BedNumber) {
        this.BedNumber = BedNumber;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public void setInsuranceProvider(String insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String toStringPatient() {
        return patientId + "," + name + "," + DOB + "," + gender + "," + bloodGroup + "," + address + "," + County + "," +
               phoneNumber + "," + email + "," + emergencyContactName + "," + emergencyContactRelation + "," + emergencyContactPhone + "," +
               AdmissionDate + "," + assignedDate + "," + roomWardNumber + "," + BedNumber + "," + insuranceProvider + "," + policyNumber;
    }
    public Patient fromPatient(String str) {
        String data[] = str.split(",");
        Patient p = new Patient();
        p.setPatientId(data[0]);
        p.setName(data[1]);
        p.setDOB(data[2]);
        p.setGender(data[3]);
        p.setBloodGroup(data[4]);
        p.setAddress(data[5]);
        p.setCounty(data[6]);
        p.setPhoneNumber(data[7]);
        p.setEmail(data[8]);
        p.setEmergencyContactName(data[9]);
        p.setEmergencyContactRelation(data[10]);
        p.setEmergencyContactPhone(data[11]);
        p.setAdmissionDate(data[12]);
        p.setAssignedDate(data[13]);
        p.setRoomWardNumber(data[14]);
        p.setBedNumber(data[15]);
        p.setInsuranceProvider(data[16]);
        p.setPolicyNumber(data[17]);
        return p;
    }
}
