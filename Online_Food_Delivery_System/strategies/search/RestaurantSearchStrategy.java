package Online_Food_Delivery_System.strategies.search;

import java.util.List;

import Online_Food_Delivery_System.entities.Restaurant;

public interface RestaurantSearchStrategy {
    List<Restaurant> filter(List<Restaurant> allRestaurants);
}
