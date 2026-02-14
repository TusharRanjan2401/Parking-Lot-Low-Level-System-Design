package extensionFloor;

import parkingSpotSingetonPattern.CarParkingSpot;
import parkingSpotSingetonPattern.ParkingLot;

import java.util.ArrayList;
import java.util.List;

public class ParkingLotBuilder {
    private List<ParkingFloor> floors;

    public ParkingLotBuilder(){
        this.floors = new ArrayList<>();
    }

    public ParkingLotBuilder addFloor(ParkingFloor floor){
        floors.add(floor);
        return this;
    }

    public ParkingLotBuilder createFloor(int floorNumer, int numOfCarSpots, int numOfBikeSpots, int... otherSpotCounts){
        ParkingFloor floor = new ParkingFloor(floorNumer);

        for(int i=0;i<numOfCarSpots; i++){
            floor.addParkingSpots(new CarParkingSpot(i+1));
        }

        floors.add(floor);
        return this;
    }

    public ParkingLot build(){
        return new ParkingLot(floors);
    }

}
