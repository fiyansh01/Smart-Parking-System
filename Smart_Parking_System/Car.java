package Smart_Parking_System;

public class Car extends Vehicle {
    private static final double First_hour_rate = 40;
    private static final double Additional_hour_rate = 20;

    protected Car(String regNumber) {
        super(regNumber, "CAR");
    }

    @Override
    public double calculateFee(long hours) {
        if(hours <= 1){
            return First_hour_rate;
        }
        return First_hour_rate + (hours - 1) * Additional_hour_rate;


    }
}
