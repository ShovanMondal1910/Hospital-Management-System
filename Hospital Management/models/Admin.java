package models;

public class Admin extends User {
    private String userID;
    private String name;
    private String dateOfBirth;
    private String gender;
    private String bloodGroup;
    private String NID;
    private String education;
    private String specialization;
    private String address;
    private String county;
    private String phoneNumber;
    private String email;
    private String fatherName;
    private String fatherNID;
    private String motherName;
    private String motherNID;
    private String maritalStatus;
    private String religion;
    private String joinAs;
    private String photo;
    private String signature;

    public Admin() 
    {
        super();
    }

    public Admin(String userID, String name, String dateOfBirth, String gender, String bloodGroup, String NID, String education,
                 String specialization, String address, String county, String phoneNumber, String email, String fatherName,
                 String fatherNID, String motherName, String motherNID, String maritalStatus, String religion, String joinAs,
                 String photo,String signature) {
        super(userID,"", email, 1);
        this.userID = userID;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.NID = NID;
        this.education = education;
        this.specialization = specialization;
        this.address = address;
        this.county = county;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.fatherName = fatherName;
        this.fatherNID = fatherNID;
        this.motherName = motherName;
        this.motherNID = motherNID;
        this.maritalStatus = maritalStatus;
        this.religion = religion;
        this.joinAs = joinAs;
        this.photo = photo;
        this.signature = signature;
    }

    public String getuserID() {
        return userID;
    }
    public void setuserID(String userID) {
        this.userID = userID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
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
    public String getNID() {
        return NID;
    }
    public void setNID(String NID) {
        this.NID = NID;
    }
    public String getEducation() {
        return education;
    }
    public void setEducation(String education) {
        this.education = education;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getCounty() {
        return county;
    }
    public void setCounty(String county) {
        this.county = county;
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
    public String getFatherName() {
        return fatherName;
    }
    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getFatherNID() {
        return fatherNID;
    }
    public void setFatherNID(String fatherNID) {
        this.fatherNID = fatherNID;
    }
    public String getMotherName() {
        return motherName;
    }
    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }
    public String getMotherNID() {
        return motherNID;
    }
    public void setMotherNID(String motherNID) {
        this.motherNID = motherNID;
    }
    public String getMaritalStatus() {
        return maritalStatus;
    }
    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }
    public String getReligion() {
        return religion;
    }
    public void setReligion(String religion) {
        this.religion = religion;
    }
    public String getJoinAs() {
        return joinAs;
    }
    public void setJoinAs(String joinAs) {
        this.joinAs = joinAs;
    }
    public String getPhoto() {
        return photo;
    }
    public void setPhoto(String photo) {
        this.photo = photo;
    }
    public void setSignature(String signature) {
    this.signature = signature;
    }
    public String getSignature() {
    return signature;
    }


    public String toStringAdmin()
    {
        String str = "User ID: " + this.userID + ", " +
             "Name: " + this.name + ", " +
             "Date of Birth: " + this.dateOfBirth + ", " +
             "Gender: " + this.gender + ", " +
             "Blood Group: " + this.bloodGroup + ", " +
             "NID: " + this.NID + ", " +
             "Education: " + this.education + ", " +
             "Specialization: " + this.specialization + ", " +
             "Address: " + this.address + ", " +
             "Country: " + this.county + ", " +
             "Phone Number: " + this.phoneNumber + ", " +
             "Email: " + this.email + ", " +
             "Father's Name: " + this.fatherName + ", " +
             "Father's NID: " + this.fatherNID + ", " +
             "Mother's Name: " + this.motherName + ", " +
             "Mother's NID: " + this.motherNID + ", " +
             "Marital Status: " + this.maritalStatus + ", " +
             "Religion: " + this.religion + ", " +
             "Join As: " + this.joinAs + ", " +
             "Photo: " + this.photo+
             "Signature"+ this.signature;

        return str;
    }
    public Admin fromAdmin(String str)
    {
        String data[] = str.split(",");

        Admin a=new Admin();
        a.setuserID(data[0]);
        a.setName(data[1]);
        a.setDateOfBirth(data[2]);
        a.setGender(data[3]);
        a.setBloodGroup(data[4]);
        a.setNID(data[5]);
        a.setEducation(data[6]);
        a.setSpecialization(data[7]);
        a.setAddress(data[8]);
        a.setCounty(data[9]);
        a.setPhoneNumber(data[10]);
        a.setEmail(data[11]);
        a.setFatherName(data[12]);
        a.setFatherNID(data[13]);
        a.setMotherName(data[14]);
        a.setMotherNID(data[15]);
        a.setMaritalStatus(data[16]);
        a.setReligion(data[17]);
        a.setJoinAs(data[18]);
        a.setPhoto(data[19]);
        a.setSignature(data[20]);
        
        return a;
    }
}