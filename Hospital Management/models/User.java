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

    // Data Conversion / Serialization Methods
    public String toStringUser() {
        return this.userID + "," + this.password + "," + this.email + "," + this.role;
    }

    public User fromUser(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }

        String[] data = str.split(",");
        User u = new User();
        if (data.length > 0) u.setUserID(data[0].trim());
        if (data.length > 1) u.setPassword(data[1].trim());
        if (data.length > 2) u.setEmail(data[2].trim());
        if (data.length > 3) {
            try {
                u.setRole(Integer.parseInt(data[3].trim()));
            } catch (NumberFormatException e) {
                u.setRole(0);
            }
        }
        return u;
    }

    @Override
    public String toString() {
        return "User{userID='" + userID + "', email='" + email + "', role=" + role + "}";
    }
}
