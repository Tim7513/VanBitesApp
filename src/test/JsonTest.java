import model.*;
import java.util.ArrayList;
import java.util.List;
//HAVE TO IMPORT LIST AND ARRAYLIST SEPERATELY, REMEMBER THAT ALWAYS

import static org.junit.jupiter.api.Assertions.assertEquals;


public class JsonTest {
    protected void checkRestaurant(String name, double rating, List<String> dishes,  Restaurant restaurant) {
        assertEquals(name, restaurant.getName());
        assertEquals(dishes, restaurant.getDishes());
        assertEquals(rating, restaurant.getRating());
    }
    protected void checkDemand(Restaurant restaurant, String dish, Demand demand) {
        assertEquals(restaurant, demand.getRestaurant());
        assertEquals(dish, demand.getDish());
    }

}
