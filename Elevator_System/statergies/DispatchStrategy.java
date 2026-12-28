package statergies;

import java.util.List;
import enums.Direction;
import models.Elevator;
public interface DispatchStrategy {
    Elevator selectElevator(List<Elevator> elevators, int floor, Direction direction);
}
