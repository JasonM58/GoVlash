package model;

public class Service {
    private int serviceID;
    private String serviceName;
    private String serviceDesc;
    private double servicePrice;
    private int serviceDuration; // dalam hari

    public Service(int serviceID, String serviceName, String serviceDesc, double servicePrice, int serviceDuration) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.serviceDesc = serviceDesc;
        this.servicePrice = servicePrice;
        this.serviceDuration = serviceDuration;
    }

    public int getServiceID() { return serviceID; }
    public String getServiceName() { return serviceName; }
    public String getServiceDesc() { return serviceDesc; }
    public double getServicePrice() { return servicePrice; }
    public int getServiceDuration() { return serviceDuration; }

    @Override
    public String toString() {
        return serviceName + " (Rp" + servicePrice + ")";
    }
}