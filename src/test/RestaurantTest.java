import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List.*;

public class RestaurantTest {
    private Restaurant testRestaurant;
    private String dish1;
    private String dish2;
    private String dish3;
    @BeforeEach
    void setup() {
        dish1 = "E";
        dish2 = "F";
        dish3 = "G";
        testRestaurant = new Restaurant("Olive Garden", 2.3);
    }
    @Test
    void testConstructor() {
        assertEquals(2.3, testRestaurant.getRating());
        assertEquals("Olive Garden", testRestaurant.getName());
        ArrayList<String> testList = new ArrayList<>();
        assertEquals(testList, testRestaurant.getDishes());
    }
    @Test
    void testSetName() {
        assertEquals("Olive Garden", testRestaurant.getName());
        testRestaurant.setName("Popeyes");
        assertEquals("Popeyes", testRestaurant.getName());
    }
    @Test
    void testSetRating()    {
        assertEquals(2.3, testRestaurant.getRating());
        testRestaurant.setRating(4.4);
        assertEquals(4.4, testRestaurant.getRating());

    }
    @Test
    void testaddDish() {
        ArrayList<String> testList0 = new ArrayList<>();
        assertEquals(testList0, testRestaurant.getDishes());
        ArrayList<String> testList = new ArrayList<>();
        testList.add(dish1);
        testList.add(dish2);
        testList.add(dish3);
        testRestaurant.addDish(dish1);
        testRestaurant.addDish(dish2);
        testRestaurant.addDish(dish3);
        testRestaurant.addDish(dish3);
        assertEquals(testList, testRestaurant.getDishes());

    }
    }


