package Smart_Parking_System;

import java.util.Locale;

public class VehicleFactory {
    public static Vehicle create(String regNumber, String vehicleType){
        if(vehicleType == null){
            throw new IllegalArgumentException("Vehicle type can't be null");

        }
        return switch (vehicleType.trim().toUpperCase(Locale.ROOT)){
            case "BIKE" -> new Bike(regNumber);
            case "CAR" -> new Car(regNumber);
            case "SUV" -> new SUV(regNumber);
            default -> throw new IllegalArgumentException("Unsupported vehicle type:" + vehicleType);
        };
    }
}
