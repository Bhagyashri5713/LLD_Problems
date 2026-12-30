package Meeting_Scheduler.strategies;

import java.util.Comparator;
import java.util.List;
import Meeting_Scheduler.entities.Room;

public class BestFitStrategy implements RoomSelectionStrategy {

    @Override
    public Room selectRoom(List<Room> availableRooms, int requiredCapacity)
    {
        return availableRooms.stream().min(Comparator.comparingInt(Room :: getCapacity)).orElse(null);
    }
    
}
