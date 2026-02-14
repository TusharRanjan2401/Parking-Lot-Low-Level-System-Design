package paymentStrategy;

import entities.DurationType;

public class BasicHourlyRateStrategy implements ParkingFeeStrategy{
    @Override
    public double calculateFee(String vehicleType, int duration, DurationType durationType) {
        switch(vehicleType.toLowerCase()){
            case "car":
                return durationType == DurationType.HOURS ? duration*10.0 : duration* 10.0 *24;

            case "bike": //bike price

            case "auto": //auto price

            default:
                return 30.0;
        }
    }
}
