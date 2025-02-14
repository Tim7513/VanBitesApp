import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.*;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
public class WishListTest {
    private WishList testWishList;
    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Restaurant restaurant3;
    private Demand demand1;
    private Demand demand2;
    private Dish dish1;
    private Dish dish2;
    private Dish dish3;

    @BeforeEach
    void setup() {
        testWishList = new WishList();
        restaurant1 = new Restaurant("Mcdonalds",5.0);
        restaurant2 = new Restaurant("KFC", 4.0);
        restaurant3 = new Restaurant("Popeyes", 4.5);
        dish1 = new Dish("A", "B");
        dish2 = new Dish ("C", "D");
        dish3 = new Dish("E", "F");
        demand1 = new Demand(restaurant1, dish1);
        demand2 = new Demand(restaurant2, dish3);
    }
    @Test
    void testConstructor() {
        ArrayList<Restaurant> testList1 = new ArrayList<>();
        ArrayList<Demand> testList2 = new ArrayList<>();

        assertEquals(null, testWishList.getRestaurants());
        assertEquals(null, testWishList.getDemands());
    }

    @Test
    void testAddRestaraunt() {
        ArrayList<Restaurant> testList = new ArrayList<>();
        assertEquals(testList, testWishList.getRestaurants());
        testWishList.addRestaurant(restaurant1);
        testList.add(restaurant1);
        assertEquals(testList, testWishList.getRestaurants());
        testList.add(restaurant2);
        testWishList.addRestaurant(restaurant2);
        assertEquals(testList, testWishList.getRestaurants());
        testWishList.addRestaurant(restaurant2);
        assertEquals(testList, testWishList.getRestaurants());


    }
    @Test
    void testRemoveRestaurant() {
        ArrayList<Restaurant> testList = new ArrayList<>();
        assertEquals(testList, testWishList.getRestaurants());
        testWishList.addRestaurant(restaurant1);
        testList.add(restaurant1);
        assertEquals(testList, testWishList.getRestaurants());
        testList.add(restaurant2);
        testWishList.addRestaurant(restaurant2);
        assertEquals(testList, testWishList.getRestaurants());
        testWishList.addRestaurant(restaurant2);
        assertEquals(testList, testWishList.getRestaurants());
        testWishList.removeRestaurant(restaurant2);
        testList.remove(restaurant2);
        assertEquals(testList, testWishList.getRestaurants());
        testList.remove(restaurant1);
        testWishList.removeRestaurant(restaurant1);
        assertEquals(testList, testWishList.getRestaurants());
    }


}
