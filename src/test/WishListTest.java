import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class WishListTest {
    private WishList testWishList;
    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Restaurant restaurant3;
    private Demand demand1;
    private Demand demand2;
    private String dish1;
    private String dish2;
    private String dish3;

    @BeforeEach
    void setup() {
        testWishList = new WishList();
        restaurant1 = new Restaurant("Mcdonalds", 5.0);
        restaurant2 = new Restaurant("KFC", 4.0);
        restaurant3 = new Restaurant("Popeyes", 4.5);
        dish1 = "A";
        dish2 = "B";
        dish3 = "M";
        demand1 = new Demand(restaurant1, dish1);
        demand2 = new Demand(restaurant2, dish3);
    }

    @Test
    void testConstructor() {
        assertTrue(testWishList.getRestaurants().isEmpty());
        assertTrue(testWishList.getDemands().isEmpty());
        assertEquals(0, testWishList.getAverageRating());
    }

    @Test
    void testAddRestaurant() {
        testWishList.addRestaurant(restaurant1);
        testWishList.addRestaurant(restaurant2);
        testWishList.addRestaurant(restaurant2); // Duplicate (shouldn't add)

        assertEquals(2, testWishList.getRestaurants().size());
        assertTrue(testWishList.getRestaurants().contains(restaurant1));
        assertTrue(testWishList.getRestaurants().contains(restaurant2));
    }

    @Test
    void testRemoveRestaurant() {
        testWishList.removeRestaurant(restaurant1); // Removing from empty list - hits "do nothing"

        testWishList.addRestaurant(restaurant1);
        testWishList.addRestaurant(restaurant2);

        testWishList.removeRestaurant(restaurant2);
        assertEquals(1, testWishList.getRestaurants().size());
        assertFalse(testWishList.getRestaurants().contains(restaurant2));

        testWishList.removeRestaurant(restaurant1);
        assertTrue(testWishList.getRestaurants().isEmpty());

        // Removing something that doesn't exist (edge case)
        testWishList.removeRestaurant(restaurant3);
        assertTrue(testWishList.getRestaurants().isEmpty());
    }

    @Test
    void testGetAverageRating() {
        assertEquals(0, testWishList.getAverageRating()); // Empty list

        testWishList.addRestaurant(restaurant1);
        testWishList.addRestaurant(restaurant2);
        assertEquals(4.5, testWishList.getAverageRating()); // (5.0 + 4.0) / 2
    }

    @Test
    void testAddDemand() {
        testWishList.addDemand(demand1);
        testWishList.addDemand(demand2);
        testWishList.addDemand(demand1); // Duplicate (shouldn't add)

        assertEquals(2, testWishList.getDemands().size());
        assertTrue(testWishList.getDemands().contains(demand1));
        assertTrue(testWishList.getDemands().contains(demand2));
    }

    @Test
    void testRemoveDemand() {
        testWishList.removeDemand(demand1); // Removing from empty list - hits "do nothing"

        testWishList.addDemand(demand1);
        testWishList.addDemand(demand2);

        testWishList.removeDemand(demand2);
        assertEquals(1, testWishList.getDemands().size());
        assertFalse(testWishList.getDemands().contains(demand2));

        testWishList.removeDemand(demand1);
        assertTrue(testWishList.getDemands().isEmpty());

        // Removing something that doesn't exist (edge case)
        testWishList.removeDemand(new Demand(restaurant3, "Z"));
        assertTrue(testWishList.getDemands().isEmpty());
    }

    @Test
    void testToJson() {
        testWishList.addRestaurant(restaurant1);
        testWishList.addRestaurant(restaurant2);
        testWishList.addDemand(demand1);
        testWishList.addDemand(demand2);

        JSONObject json = testWishList.toJson();

        JSONArray restaurantsArray = json.getJSONArray("restaurants");
        JSONArray demandsArray = json.getJSONArray("demands");

        assertEquals(2, restaurantsArray.length());
        assertEquals(2, demandsArray.length());
        assertEquals(0, json.getDouble("averageRating")); // averageRating field directly stored (not recalculated in toJson)
    }
}