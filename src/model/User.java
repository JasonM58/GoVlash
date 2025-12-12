package model;
import java.sql.Date;

public class User {
    private int userID;
    private String userName;
    private String userEmail;
    private String userRole;
    private Date userDOB;
    // Constructor, Getters only needed ones for UI
    public User(int id, String name, String email, String role, Date dob) {
        this.userID = id; this.userName = name; this.userEmail = email; this.userRole = role; this.userDOB = dob;
    }
    
    public int getUserID() { return userID; }
    public String getUserName() { return userName; }
    public String getUserRole() { return userRole; }
    @Override public String toString() { return userName; } // Untuk ComboBox
}