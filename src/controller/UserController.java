package controller;

import dataaccess.UserDA;
import model.User;
import java.time.LocalDate;
import java.time.Period;

public class UserController {
    private UserDA userDA = new UserDA();
    
    // Login session storage
    public static User currentUser; 

    public String validateRegister(String name, String email, String pass, String confPass, String gender, LocalDate dob) {
        if(name.isEmpty()) return "Username cannot be empty";
        if(!email.endsWith("@email.com")) return "Email must end with @email.com";
        if(pass.length() < 6) return "Password min 6 chars";
        if(!pass.equals(confPass)) return "Passwords do not match";
        if(gender == null) return "Select gender";
        if(dob == null || Period.between(dob, LocalDate.now()).getYears() < 12) return "Must be at least 12 years old";
        
        // Jika valid, panggil DataAccess
        userDA.addUser(name, email, pass, gender, java.sql.Date.valueOf(dob), "Customer");
        return "Success";
    }

    public boolean login(String email, String pass) {
        User user = userDA.login(email, pass);
        if (user != null) {
            currentUser = user; // Set Session
            return true;
        }
        return false;
    }
}