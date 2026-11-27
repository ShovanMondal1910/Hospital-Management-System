package models;

public class Admin extends User {
    // Fields specific to Admin (userID, email, password, and role are inherited from User)
    private String name;
    private String photo;
    private String gender;
    private String NID;
    private String address;
    private String phoneNumber;
    private String joinAs;

    // Constructors
    public Admin() {
        super();
    }

    public Admin(String userID, String name, String photo, String gender, String NID,
                 String address, String phoneNumber, String email, String joinAs) {
        super(userID, "", email, 1);
        this.name = name;
        this.photo = photo;
        this.gender = gender;
        this.NID = NID;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.joinAs = joinAs;
    }

    // Getters and Setters for userID (maintains compatibility with both namings)
    public String getuserID() {
        return this.userID;
    }

    public void setuserID(String userID) {
        this.userID = userID;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNID() {
        return NID;
    }

    public void setNID(String NID) {
        this.NID = NID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getJoinAs() {
        return joinAs;
    }

    public void setJoinAs(String joinAs) {
        this.joinAs = joinAs;
    }

    public String toStringAdmin() {
        return "User ID: " + this.userID + ", " +
                "Name: " + this.name + ", " +
                "Photo: " + this.photo + ", " +
                "Gender: " + this.gender + ", " +
                "NID: " + this.NID + ", " +
                "Address: " + this.address + ", " +
                "Phone Number: " + this.phoneNumber + ", " +
                "Email: " + this.email + ", " +
                "Join As: " + this.joinAs;
    }

    @Override
    public String toString() {
        return toStringAdmin();
    }
}
