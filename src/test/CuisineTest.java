import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import model.*;

public class CuisineTest {
    private Cuisine testCuisine;
    private Restaurant restaurant1;
    private Restaurant restaurant2; 
    private Restaurant restaurant3;

    @BeforeEach
    public void setUp() {
        testCuisine = new Cuisine("Canadian");
        restaurant1 = new Restaurant("Mcdonalds", 5.0);
        restaurant2 = new Restaurant("KFC", 4.0);
        restaurant3 = new Restaurant("Popeyes", 4.5);
    }

    @Test
    void testConstructor() {
        assertEquals("Canadian", testCuisine.getName());
        ArrayList<Restaurant> testList = new ArrayList<>();
        assertEquals(testList, testCuisine.getRestaurants());
    }

    @Test
    void testSetName() {
        assertEquals("Canadian", testCuisine.getName());
        testCuisine.setName("American");
        assertEquals("American", testCuisine.getName());
        testCuisine.setName("American");
        assertEquals("American", testCuisine.getName());
    }

    @Test
    void testaddRestaurant() {
        ArrayList<Restaurant> testList0 = new ArrayList<>();
        assertEquals(testList0, testCuisine.getRestaurants());
        ArrayList<Restaurant> testList = new ArrayList<>();
        testList.add(restaurant1);
        testList.add(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        assertEquals(testList, testCuisine.getRestaurants());
    }

    @Test
    void testAddRestaurantDuplicateTest() {
        ArrayList<Restaurant> testList0 = new ArrayList<>();
        assertEquals(testList0, testCuisine.getRestaurants());
        ArrayList<Restaurant> testList = new ArrayList<>();
        testList.add(restaurant1);
        testList.add(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        assertEquals(testList, testCuisine.getRestaurants());
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        testCuisine.addRestaurant(restaurant1);
        testCuisine.addRestaurant(restaurant2);
        assertEquals(testList, testCuisine.getRestaurants());
    }
}
