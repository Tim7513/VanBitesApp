import model.Cuisine;
import model.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CuisineTest {

    private Cuisine cuisine;
    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Restaurant restaurant3;

    @BeforeEach
    void setUp() {
        cuisine = new Cuisine("Canadian");
        restaurant1 = new Restaurant("Mcdonalds", "5.0", "", "");
        restaurant2 = new Restaurant("KFC", "4.0", "", "");
        restaurant3 = new Restaurant("Popeyes", "4.5", "", "");
    }

    @Test
    void testConstructor() {
        assertEquals("Canadian", cuisine.getName());
        assertTrue(cuisine.getRestaurants().isEmpty());
    }

    @Test
    void testSetName() {
        assertEquals("Canadian", cuisine.getName());
        cuisine.setName("American");
        assertEquals("American", cuisine.getName());
    }

    @Test
    void testAddRestaurant() {
        assertTrue(cuisine.getRestaurants().isEmpty());

        cuisine.addRestaurant(restaurant1);
        cuisine.addRestaurant(restaurant2);

        List<Restaurant> restaurants = cuisine.getRestaurants();
        assertEquals(2, restaurants.size());
        assertTrue(restaurants.contains(restaurant1));
        assertTrue(restaurants.contains(restaurant2));
    }

    @Test
    void testAddDuplicateRestaurant() {
        cuisine.addRestaurant(restaurant1);
        cuisine.addRestaurant(restaurant1);
        cuisine.addRestaurant(restaurant2);
        cuisine.addRestaurant(restaurant2);

        List<Restaurant> restaurants = cuisine.getRestaurants();
        assertEquals(2, restaurants.size()); // No duplicates should be added
        assertTrue(restaurants.contains(restaurant1));
        assertTrue(restaurants.contains(restaurant2));
    }

    @Test
    void testAddMultipleRestaurants() {
        cuisine.addRestaurant(restaurant1);
        cuisine.addRestaurant(restaurant2);
        cuisine.addRestaurant(restaurant3);

        List<Restaurant> restaurants = cuisine.getRestaurants();
        assertEquals(3, restaurants.size());
        assertTrue(restaurants.contains(restaurant1));
        assertTrue(restaurants.contains(restaurant2));
        assertTrue(restaurants.contains(restaurant3));
    }

    @Test
    void testToJson() {
        cuisine.addRestaurant(restaurant1);
        cuisine.addRestaurant(restaurant2);

        var json = cuisine.toJson();
        assertEquals("Canadian", json.getString("name"));
        assertEquals(2, json.getJSONArray("restaurants").length());
    }
}