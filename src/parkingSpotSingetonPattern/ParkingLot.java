package parkingSpotSingetonPattern;

import vehicleFactoryPattern.Vehicle;

import java.util.List;

public class ParkingLot {

    //change ParkingSpots --> ParingFloor and parkingSpots --> floors;

    public List<ParkingSpot> parkingSpots;

    public ParkingLot(List<ParkingSpot> parkingSpots){
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailableSpot(String vehicleType){
        for(ParkingSpot spot: parkingSpots){
            if(!spot.isOccupied() && spot.getSpotType().equals(vehicleType)){
                return spot;
            }
        }
        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot spot = findAvailableSpot(vehicle.getVehicleType());
        if(spot != null){
            spot.parkVehicle(vehicle);
            System.out.println("Vehicle parked at "+ spot.getSpotNumber());
            return spot;
        }
        System.out.println("No parking spot available for "+vehicle.getVehicleType()+" !");
        return null;
    }

    public void vacateSpot(ParkingSpot spot, Vehicle vehicle){
        if(spot!=null && spot.isOccupied() && spot.getVehicle().equals(vehicle)){
            spot.vacate();
            System.out.println("Spot vacated!");
        }else{
            System.out.println("Invalid option!");
        }
    }

    public ParkingSpot getSpotByNumber(int spotNumber){
        for(ParkingSpot spot: parkingSpots){
            if(spot.getSpotNumber() == spotNumber){
                return spot;
            }
        }
        return null;
    }
}
