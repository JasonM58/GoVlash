package model;
import java.sql.Date;

public class Transaction {
    private int transactionID;
    private String customerName; // Join result
    private String serviceName;
    private String transactionStatus;
    private int customerID;
    
    // Constructor untuk list view
    public Transaction(int id, String custName, String servName, String status, int custID) {
        this.transactionID = id; this.customerName = custName; this.serviceName = servName; 
        this.transactionStatus = status; this.customerID = custID;
    }
    // Getters...
    public int getTransactionID() { return transactionID; }
    public String getCustomerName() { return customerName; }
    public String getServiceName() { return serviceName; }
    public String getTransactionStatus() { return transactionStatus; }
    public int getCustomerID() { return customerID; }
}