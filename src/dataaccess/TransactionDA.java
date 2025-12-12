package dataaccess;

import database.Connect;
import model.Transaction;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale; 

public class TransactionDA {
    private Connect db = Connect.getInstance();

    public void insertTransaction(int serviceID, int customerID, double weight, String notes) {
        String query = String.format(Locale.US, 
            "INSERT INTO Transaction (serviceID, customerID, transactionDate, transactionStatus, totalWeight, transactionNotes) " +
            "VALUES (%d, %d, CURDATE(), 'Pending', %f, '%s')", 
            serviceID, customerID, weight, notes);
        
        System.out.println("Executing Query: " + query);
        
        db.execUpdate(query);
    }

    public List<Transaction> getTransactionsByStatus(String status) {
        List<Transaction> list = new ArrayList<>();
        // Join table untuk dapat nama customer dan service
        String query = "SELECT t.transactionID, u.userName, s.serviceName, t.transactionStatus, t.customerID " +
                       "FROM Transaction t " +
                       "JOIN User u ON t.customerID = u.userID " +
                       "JOIN Service s ON t.serviceID = s.serviceID " +
                       "WHERE t.transactionStatus = '" + status + "'";
        ResultSet rs = db.execQuery(query);
        try {
            while(rs.next()) {
                list.add(new Transaction(rs.getInt("transactionID"), rs.getString("userName"), 
                        rs.getString("serviceName"), rs.getString("transactionStatus"), rs.getInt("customerID")));
            }
        } catch(SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Transaction> getAssignedOrders(int laundryStaffID) {
        List<Transaction> list = new ArrayList<>();
        String query = "SELECT t.transactionID, u.userName, s.serviceName, t.transactionStatus, t.customerID " +
                       "FROM Transaction t " +
                       "JOIN User u ON t.customerID = u.userID " +
                       "JOIN Service s ON t.serviceID = s.serviceID " +
                       "WHERE t.laundryStaffID = " + laundryStaffID + " AND t.transactionStatus != 'Finished'";
        ResultSet rs = db.execQuery(query);
        try {
            while(rs.next()) {
                list.add(new Transaction(rs.getInt("transactionID"), rs.getString("userName"), 
                        rs.getString("serviceName"), rs.getString("transactionStatus"), rs.getInt("customerID")));
            }
        } catch(SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void assignOrder(int transactionID, int receptionistID, int staffID) {
        String query = String.format("UPDATE Transaction SET receptionistID=%d, laundryStaffID=%d, transactionStatus='Assigned' WHERE transactionID=%d", 
                receptionistID, staffID, transactionID);
        db.execUpdate(query);
    }

    public void markAsFinished(int transactionID) {
        String query = "UPDATE Transaction SET transactionStatus='Finished' WHERE transactionID=" + transactionID;
        db.execUpdate(query);
    }
}