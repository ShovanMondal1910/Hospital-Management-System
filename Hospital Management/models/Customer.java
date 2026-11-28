package models;

public class Customer extends User {
    // Fields specific to Customer (userID, email, password, and role=3 are inherited from User)
    private String name;
    private String gender;
    private String NID;
    private String address;
    private String phoneNumber;
    private String customerType;

    // Default Constructor
    public Customer() {
        super();
        this.role = 3;
    }

    // Parameterized Constructor
    public Customer(String userID, String name, String gender, String NID,
                    String address, String phoneNumber, String email, String customerType) {
        super(userID, "", email, 3);
        this.name = name;
        this.gender = gender;
        this.NID = NID;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.customerType = customerType;
    }

    // Getters and Setters for userID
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

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    // Convenience Aliases for compatibility
    public String getPatientType() {
        return customerType;
    }

    public void setPatientType(String patientType) {
        this.customerType = patientType;
    }

    public String getJoinAs() {
        return customerType;
    }

    public void setJoinAs(String joinAs) {
        this.customerType = joinAs;
    }

    // Serialization to plain comma-separated values
    public String toStringCustomer() {
        return this.userID + ", " +
                this.name + ", " +
                this.gender + ", " +
                this.NID + ", " +
                this.address + ", " +
                this.phoneNumber + ", " +
                this.email + ", " +
                this.customerType;
    }

    @Override
    public String toString() {
        return toStringCustomer();
    }
}
