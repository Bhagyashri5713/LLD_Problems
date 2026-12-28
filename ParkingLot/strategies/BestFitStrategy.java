package ParkingLot.strategies;

import java.util.List;

import ParkingLot.enums.VehicleSize;
import ParkingLot.models.ParkingFloor;
import ParkingLot.models.ParkingSpot;

public class BestFitStrategy implements SpotAllocationStrategy {
     @Override
    public ParkingSpot findSpot(List<ParkingFloor> floors, VehicleSize size) 
    {
        for (VehicleSize spotSize : VehicleSize.values()) {
            if (spotSize.ordinal() < size.ordinal()) {
                continue;  // Spot too small
            }
            for (ParkingFloor floor : floors) {
                for (ParkingSpot spot : floor.getSpots()) {
                    if (spot.isAvailable() && spot.getSize() == spotSize) {
                        return spot;
                    }
                }
            }
        }
        return null;
    }
}
