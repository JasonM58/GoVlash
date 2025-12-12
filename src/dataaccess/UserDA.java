package dataaccess;

import database.Connect;
import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDA {
    private Connect db = Connect.getInstance();

    public User login(String email, String password) {
        String query = String.format("SELECT * FROM User WHERE userEmail='%s' AND userPassword='%s'", email, password);
        ResultSet rs = db.execQuery(query);
        try {
            if (rs.next()) {
                return new User(rs.getInt("userID"), rs.getString("userName"), 
                        rs.getString("userEmail"), rs.getString("userRole"), rs.getDate("userDOB"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<User> getUsersByRole(String role) {
        List<User> list = new ArrayList<>();
        String query = "SELECT * FROM User WHERE userRole = '" + role + "'";
        ResultSet rs = db.execQuery(query);
        try {
            while (rs.next()) {
                list.add(new User(rs.getInt("userID"), rs.getString("userName"), 
                        rs.getString("userEmail"), rs.getString("userRole"), rs.getDate("userDOB")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    // Method register/add user disederhanakan
    public void addUser(String name, String email, String pass, String gender, Date dob, String role) {
        String query = String.format("INSERT INTO User VALUES (NULL, '%s', '%s', '%s', '%s', '%s', '%s')", 
                name, email, pass, gender, dob.toString(), role);
        db.execUpdate(query);
    }
}