package ParkingLot.strategies;

import java.util.List;

import ParkingLot.enums.VehicleSize;
import ParkingLot.models.ParkingFloor;
import ParkingLot.models.ParkingSpot;

public class NearestFirstStrategy implements SpotAllocationStrategy{
     @Override
    public ParkingSpot findSpot(List<ParkingFloor> floors, VehicleSize size) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(size);
            if (spot != null) {
                return spot;
            }
        }
        return null;
    }
}
