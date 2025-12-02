package models;

public class User {
    protected String userID;
    protected String password;
    protected String email;
    protected int role;

    public User() 
    {

    }
    public User(String userID, String password, String email, int role) 
    {
        this.userID = userID;
        this.password = password;
        this.email = email;
        this.role = role;
    }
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
    
    public String toStringUser()
    {
        String str=this.userID + "," + this.password + "," + this.email + "," + this.role;
        return str;
    }
    public User fromUser(String str)
    {
        String data[] = str.split(",");

        User u=new User();
        u.setUserID(data[0]);
        u.setPassword(data[1]);
        u.setEmail(data[2]);
        u.setRole(Integer.parseInt(data[3]));
        return u;
    }
}
