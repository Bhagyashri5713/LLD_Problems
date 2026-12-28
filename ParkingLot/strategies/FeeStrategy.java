package ParkingLot.strategies;

import ParkingLot.models.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket ticket);
}
