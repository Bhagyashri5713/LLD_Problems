package Online_Food_Delivery_System.oberver;

import Online_Food_Delivery_System.entities.Order;
public interface OrderObserver {
    void onUpdate(Order order);
}
