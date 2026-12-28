package ParkingLot.models;

import ParkingLot.enums.VehicleSize;

public class Truck extends Vehicle {
     public Truck(String licensePlate) {
        super(licensePlate, VehicleSize.LARGE);
    }
}
