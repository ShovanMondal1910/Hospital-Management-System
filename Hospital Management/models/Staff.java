package models;

public class Staff extends User {
    private String name;
    private String gender;
    private String NID;
    private String address;
    private String phoneNumber;
    private String joinAs;

    public Staff() {
        super();
    }

    public Staff(String userID, String name, String gender, String NID,
            String address, String phoneNumber, String email, String joinAs) {
        super(userID, "", email, 2);
        this.name = name;
        this.gender = gender;
        this.NID = NID;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.joinAs = joinAs;
    }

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

    public String toStringStaff(){
        return this.userID +", " +
                this.name +", " +
                this.gender +", " +
                this.NID +", " +
                this.address +", " +
                this.phoneNumber +", " +
                this.email +", " +
                this.joinAs;
    }
    @Override 
    public String toString()
    {
        return  toStringStaff();
    }
}
