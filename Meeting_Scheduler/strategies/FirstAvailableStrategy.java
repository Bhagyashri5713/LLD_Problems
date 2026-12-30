package Meeting_Scheduler.strategies;

import java.util.List;

import Meeting_Scheduler.entities.Room;

public class FirstAvailableStrategy implements RoomSelectionStrategy {

    @Override
    public Room selectRoom(List<Room> availableRooms, int requiredCapacity)
    {
        return availableRooms.isEmpty() ? null : availableRooms.get(0);
    }
    
}
