package Online_Food_Delivery_System.strategies.search;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import Online_Food_Delivery_System.entities.Address;
import Online_Food_Delivery_System.entities.Restaurant;

public class SearchByProximityStrategy implements RestaurantSearchStrategy {
   private final Address userLocation;
    private final double maxDistance;

    public SearchByProximityStrategy(Address userLocation, double maxDistance) {
        this.userLocation = userLocation;
        this.maxDistance = maxDistance;
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> allRestaurants) {
        return allRestaurants.stream()
                .filter(r -> userLocation.distanceTo(r.getAddress()) <= maxDistance)
                .sorted(Comparator.comparingDouble(r -> userLocation.distanceTo(r.getAddress())))
                .collect(Collectors.toList());
    }
    
}
