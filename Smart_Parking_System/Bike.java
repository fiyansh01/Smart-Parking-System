package Smart_Parking_System;

public class Bike extends Vehicle {
    private static final double First_hour_rate = 20.0;
    private static final double Additional_hour_rate = 10.0;

    protected Bike(String regNumber) {
        super(regNumber, "Bike");
    }

    @Override
    public double calculateFee(long hours) {
        if(hours <= 1){
            return First_hour_rate;
        }
        return First_hour_rate + (hours - 1) * Additional_hour_rate;
    }
}
