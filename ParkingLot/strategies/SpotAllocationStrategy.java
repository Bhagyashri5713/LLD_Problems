package ParkingLot.strategies;

import java.util.List;

import ParkingLot.enums.VehicleSize;
import ParkingLot.models.ParkingSpot;
import ParkingLot.models.ParkingFloor;

public interface SpotAllocationStrategy {
    ParkingSpot findSpot(List<ParkingFloor> floors, VehicleSize size);
}
