package Meeting_Scheduler.strategies;

import java.util.List;

import Meeting_Scheduler.entities.Room;

public interface RoomSelectionStrategy {
    Room selectRoom(List<Room> availableRooms, int requiredCapacity);
}
