import entities.DurationType;
import extensionFloor.ParkingLotBuilder;
import parkingSpotSingetonPattern.CarParkingSpot;
import parkingSpotSingetonPattern.ParkingLot;
import parkingSpotSingetonPattern.ParkingSpot;
import paymentStrategy.BasicHourlyRateStrategy;
import paymentStrategy.CashPayment;
import paymentStrategy.ParkingFeeStrategy;
import vehicleFactoryPattern.Vehicle;
import vehicleFactoryPattern.VehicleFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //main for builder parkinglot multiple floor extension
//        ParkingLot parkingLot = new ParkingLotBuilder()
//                .createFloor(1,2,2)
//                .createFloor(2,3,1,1,1)
//                .build();



        List<ParkingSpot> parkingSpot = new ArrayList<>();
        parkingSpot.add(new CarParkingSpot(1));
        parkingSpot.add(new CarParkingSpot(2));

        ParkingLot parkingLot = new ParkingLot(parkingSpot);

        ParkingFeeStrategy basicHourlyRateStrategy = new BasicHourlyRateStrategy();

        Vehicle car1 = VehicleFactory.createVehicle("Car", "CAR123", basicHourlyRateStrategy);

        ParkingSpot carSpot = parkingLot.parkVehicle(car1);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Select payment method: ");
        System.out.println("1. Credit card");
        System.out.println("2. Cash");

        int paymentMethod = scanner.nextInt();

        if(carSpot!=null){
            double carFee = car1.calculateFee(DurationType.HOURS);
            PaymentStrategy carPaymentStrategy = getPaymentStrategy(paymentMethod, carFee);
            parkingLot.vacateSpot(carSpot, car1);
        }

        scanner.close();
    }

    private static PaymentStrategy getPaymentStrategy(int paymentMethod,double fee){
        switch (paymentMethod){
            case 1:
                return new CashPayment(fee);
            default:
                System.out.println("Invalid choice!");

                return new CashPayment(fee);
        }
    }
}