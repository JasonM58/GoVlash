package dataaccess;

import database.Connect;
import model.Service;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceDA {
    private Connect db = Connect.getInstance();

    // 1. Get All Services (Untuk Admin & Customer)
    public List<Service> getAllServices() {
        List<Service> list = new ArrayList<>();
        String query = "SELECT * FROM Service";
        ResultSet rs = db.execQuery(query);
        try {
            while (rs.next()) {
                list.add(new Service(
                    rs.getInt("serviceID"),
                    rs.getString("serviceName"),
                    rs.getString("serviceDesc"),
                    rs.getDouble("servicePrice"),
                    rs.getInt("serviceDuration")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Add Service (Untuk Admin)
    public void addService(String name, String desc, double price, int duration) {
        String query = String.format("INSERT INTO Service VALUES (NULL, '%s', '%s', %f, %d)", 
                name, desc, price, duration);
        db.execUpdate(query);
    }

    // 3. Update Service (Untuk Admin)
    public void updateService(int id, String name, String desc, double price, int duration) {
        String query = String.format("UPDATE Service SET serviceName='%s', serviceDesc='%s', servicePrice=%f, serviceDuration=%d WHERE serviceID=%d", 
                name, desc, price, duration, id);
        db.execUpdate(query);
    }

    // 4. Delete Service (Untuk Admin)
    public void deleteService(int id) {
        String query = "DELETE FROM Service WHERE serviceID=" + id;
        db.execUpdate(query);
    }
    
    // Helper: Get Service by ID (Jika diperlukan untuk validasi)
    public Service getServiceByID(int id) {
        String query = "SELECT * FROM Service WHERE serviceID = " + id;
        ResultSet rs = db.execQuery(query);
        try {
            if(rs.next()) {
                return new Service(
                    rs.getInt("serviceID"),
                    rs.getString("serviceName"),
                    rs.getString("serviceDesc"),
                    rs.getDouble("servicePrice"),
                    rs.getInt("serviceDuration")
                );
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}