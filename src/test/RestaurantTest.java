import model.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    private Restaurant restaurant;
    private String dish1;
    private String dish2;
    private String dish3;

    @BeforeEach
    void setUp() {
        restaurant = new Restaurant("Olive Garden", "2.3", "", "");
        dish1 = "Spaghetti";
        dish2 = "Lasagna";
        dish3 = "Breadsticks";
    }

    @Test
    void testConstructor() {
        assertEquals("Olive Garden", restaurant.getName());
        assertEquals("2.3", restaurant.getRating());
        assertTrue(restaurant.getDishes().isEmpty());
    }

    @Test
    void testSetName() {
        restaurant.setName("Popeyes");
        assertEquals("Popeyes", restaurant.getName());
    }

    @Test
    void testSetRating() {
        restaurant.setRating("4.4");
        assertEquals("4.4", restaurant.getRating());
    }

    @Test
    void testAddDish() {
        restaurant.addDish(dish1);
        restaurant.addDish(dish2);
        restaurant.addDish(dish3);

        List<String> dishes = restaurant.getDishes();
        assertEquals(3, dishes.size());
        assertTrue(dishes.contains(dish1));
        assertTrue(dishes.contains(dish2));
        assertTrue(dishes.contains(dish3));
    }

    @Test
    void testAddDuplicateDish() {
        restaurant.addDish(dish1);
        restaurant.addDish(dish1);
        restaurant.addDish(dish2);
        restaurant.addDish(dish2);

        List<String> dishes = restaurant.getDishes();
        assertEquals(2, dishes.size());  // Duplicates should not be added
        assertTrue(dishes.contains(dish1));
        assertTrue(dishes.contains(dish2));
    }

    @Test
    void testSetDishes() {
        ArrayList<String> newDishes = new ArrayList<>();
        newDishes.add(dish1);
        newDishes.add(dish2);
        restaurant.setDishes(newDishes);

        assertEquals(2, restaurant.getDishes().size());
        assertTrue(restaurant.getDishes().contains(dish1));
        assertTrue(restaurant.getDishes().contains(dish2));
    }

    @Test
    void testToJson() {
        restaurant.addDish(dish1);
        restaurant.addDish(dish2);

        var json = restaurant.toJson();
        assertEquals("Olive Garden", json.getString("name"));
        assertEquals(2.3, json.getDouble("rating"));
        assertEquals(2, json.getJSONArray("dishes").length());
        assertEquals(dish1, json.getJSONArray("dishes").getString(0));
        assertEquals(dish2, json.getJSONArray("dishes").getString(1));
    }
}