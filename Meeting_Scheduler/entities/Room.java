package Meeting_Scheduler.entities;

import Meeting_Scheduler.enums.RoomType;

public class Room {
    private String id;
    private String name;
    private RoomType type;
    private int capacity;

     public Room(String id, String name, RoomType roomType, int capacity) {
        this.id = id;
        this.name = name;
        this.type = roomType;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public RoomType getRoomType() { return type; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return name + " (" + type + ", capacity: " + capacity + ")";
    }
}
