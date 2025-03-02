import model.*;
import java.util.ArrayList;
import java.util.List;
//HAVE TO IMPORT LIST AND ARRAYLIST SEPERATELY, REMEMBER THAT ALWAYS

import static org.junit.jupiter.api.Assertions.assertEquals;


public class JsonTest {
    protected void checkRestaurant(String name, double rating, List<String> dishes, Restaurant restaurant) {
        assertEquals(name, restaurant.getName());
        assertEquals(rating, restaurant.getRating());
        assertEquals(dishes, restaurant.getDishes());
    }
    protected void checkDemand(Restaurant expectedRestaurant, String expectedDish, Demand actualDemand) {
        assertEquals(expectedDish, actualDemand.getDish());
    
        Restaurant actualRestaurant = actualDemand.getRestaurant();
        assertEquals(expectedRestaurant.getName(), actualRestaurant.getName());
        assertEquals(expectedRestaurant.getRating(), actualRestaurant.getRating());
        assertEquals(expectedRestaurant.getDishes(), actualRestaurant.getDishes());
    }

}
