package Smart_Parking_System;

public abstract class Vehicle {
    private final String regNumber;
    protected final String vehicleType;

    public String getRegNumber() {
        return regNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    protected Vehicle(String regNumber, String vehicleType) {
        this.regNumber = regNumber;
        this.vehicleType = vehicleType;
    }
    public abstract double calculateFee(long hours);
}
