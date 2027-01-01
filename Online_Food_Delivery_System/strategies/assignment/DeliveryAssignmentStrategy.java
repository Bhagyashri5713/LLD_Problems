package Online_Food_Delivery_System.strategies.assignment;

import java.util.List;
import java.util.Optional;

import Online_Food_Delivery_System.entities.DeliveryAgent;
import Online_Food_Delivery_System.entities.Order;

public interface DeliveryAssignmentStrategy {
    Optional<DeliveryAgent> findAgent(Order order, List<DeliveryAgent> agents);
}
