package vehicleFactoryPattern;

import paymentStrategy.ParkingFeeStrategy;

public abstract class Vehicle {
    protected String licensePlate;
    protected String vehicleType;
    private ParkingFeeStrategy feeStrategy;

    public Vehicle(String licensePlate, String vehicleType, ParkingFeeStrategy feeStrategy){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.feeStrategy = feeStrategy;
    }

    public String getVehicleType(){
        return vehicleType;
    }

    public String getLicensePlate(){
        return licensePlate;
    }
}
