package Online_Food_Delivery_System.entities;

import java.util.UUID;
import Online_Food_Delivery_System.oberver.*;

public abstract class User implements OrderObserver {
    private final String id;
    private String name;
    //private String phone;

    public User(String name, String phone) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        //this.phone = phone;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}
