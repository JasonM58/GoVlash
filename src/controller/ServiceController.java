package controller;

import dataaccess.ServiceDA;
import model.Service;
import java.util.List;

public class ServiceController {
    private ServiceDA serviceDA = new ServiceDA();

    public List<Service> getAllServices() {
        return serviceDA.getAllServices();
    }

    // Validasi Add Service sesuai soal
    public String validateAddService(String name, String desc, String priceStr, String durStr) {
        if(name.isEmpty()) return "Service Name cannot be empty";
        if(name.length() > 50) return "Name max 50 chars";
        
        if(desc.isEmpty()) return "Description cannot be empty";
        if(desc.length() > 250) return "Description max 250 chars";
        
        double price;
        try {
            price = Double.parseDouble(priceStr);
            if(price <= 0) return "Price must be > 0";
        } catch (NumberFormatException e) {
            return "Price must be numeric";
        }

        int duration;
        try {
            duration = Integer.parseInt(durStr);
            if(duration < 1 || duration > 30) return "Duration must be 1-30 days";
        } catch (NumberFormatException e) {
            return "Duration must be numeric";
        }

        // Jika lolos validasi, simpan ke DB
        serviceDA.addService(name, desc, price, duration);
        return "Success";
    }
    
    // Validasi Delete
    public void deleteService(int id) {
        serviceDA.deleteService(id);
    }
}