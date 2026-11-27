package models;

public class User {
    // Fields
    protected String userID;
    protected String password;
    protected String email;
    protected int role;

    // Constructors
    public User() {
    }

    public User(String userID, String password, String email, int role) {
        this.userID = userID;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    // Getters and Setters
    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public String toStringUser() {
        return "User ID: " + this.userID + ", " +
                "Password: " + this.password + ", " +
                "Email: " + this.email + ", " +
                "Role: " + this.role;
    }

    @Override
    public String toString() {
        return toStringUser();
    }
}
