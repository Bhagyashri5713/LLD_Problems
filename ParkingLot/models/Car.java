package ParkingLot.models;

import ParkingLot.enums.VehicleSize;

public class Car extends Vehicle{
     public Car(String licensePlate) {
        super(licensePlate, VehicleSize.MEDIUM);
    }    
}
