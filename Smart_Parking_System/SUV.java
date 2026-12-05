package Smart_Parking_System;

public class SUV extends Vehicle {
    private static final double First_hour_rate = 60;
    private static final double Additional_hour_rate = 30;

    protected SUV(String regNumber) {
        super(regNumber, vehicleType);
    }

    @Override
    public double calculateFee(long hours) {
        if(hours <= 1){
            return First_hour_rate;
        }
        return First_hour_rate + (hours - 1) * Additional_hour_rate;


    }
}
