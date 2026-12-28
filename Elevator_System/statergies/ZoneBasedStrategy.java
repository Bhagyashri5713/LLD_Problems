package statergies;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import enums.Direction;
import enums.ElevatorState;
import exceptions.ElevatorException;
import models.Elevator;

public class ZoneBasedStrategy implements DispatchStrategy {
    
    private final Map<Integer,Integer> zoneAssignments;

    public ZoneBasedStrategy(int totalFloors, int numElevators)
    {
        this.zoneAssignments = new HashMap<>();
        int foolrsPerZone = totalFloors / numElevators;;
        int reminder = totalFloors % numElevators;

        int floorStart = 1;
        for(int i=0;i<numElevators; i++)
        {
            int zoneSize = foolrsPerZone + (i < reminder ? 1 : 0);
            for(int f = floorStart; f < floorStart + zoneSize; f++)
            {
                zoneAssignments.put(f, i);
            }
            floorStart += zoneSize;
        }
    }

    @Override 
    public Elevator selectElevator(List<Elevator> elevators, int floor, Direction direction)
    {
        Integer assignmentIdx = zoneAssignments.get(floor);

        if(assignmentIdx != null && assignmentIdx < elevators.size())
        {
                Elevator assigned = elevators.get(assignmentIdx);
                if(assigned.getState() != ElevatorState.OUT_OF_SERVICE)
                {
                    return assigned;
                }
        }

        // Fallback: find nearest available elevator
        Elevator fallback = null;
        int minDistance = Integer.MAX_VALUE;
        for (Elevator elevator : elevators) {
            if (elevator.getState() != ElevatorState.OUT_OF_SERVICE) {
                int distance = Math.abs(elevator.getCurrentFloor() - floor);
                if (distance < minDistance) {
                    minDistance = distance;
                    fallback = elevator;
                }
            }
        }

        if (fallback == null) {
            throw new ElevatorException("No available elevator for floor " + floor);
        }

        return fallback;
    }
}
