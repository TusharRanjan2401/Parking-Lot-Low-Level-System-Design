package vehicleFactoryPattern;

import paymentStrategy.ParkingFeeStrategy;

public class VehicleFactory {
    public static Vehicle createVehicle(String vehicleType, String licensePlate, ParkingFeeStrategy feeStrategy){
        if(vehicleType.equalsIgnoreCase("Car")){
            return new CarVehicle(licensePlate,feeStrategy);
        }
        return new BikeVehicle(licensePlate, feeStrategy);
    }
}
