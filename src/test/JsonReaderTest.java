import model.*;
import persistence.JsonReader;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.List.*;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest{   

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            WishList wl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWishList() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyWorkRoom.json");
        //WHAT DOES THIS MEAN???
        try {
            WishList wl = reader.read(); 
            List<String> stubList = new ArrayList<>();
            assertEquals(stubList, wl.getDemands());
            assertEquals(stubList, wl.getRestaurants());
            assertEquals(0, wl.getAverageRating());
         } catch (IOException e) {
            fail("Couldn't read from file");       
        }
    }

    @Test
    void testReaderGeneralWishList() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWorkRoom.json");
        //WHAT DOES THIS MEAN?
        try {
            WishList wl = reader.read();
            List<String> stubList = new ArrayList<>();
            assertEquals(stubList, wl.getDemands());
            assertEquals(stubList, wl.getRestaurants());
            assertEquals(0, wl.getAverageRating());
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(2, restaurants.size());
            List<String> testList = new ArrayList<>();
            testList.add("Scallops");
            testList.add("Lobster Bisque");
            List<String> testList1 = new ArrayList<>();
            testList.add("Fettucine Alfredo");
            testList.add("Spaghetti");
            checkRestaurant("Baobei", 4.5, testList, restaurants.get(0));
            checkRestaurant("Fiorino", 4.3, testList1, restaurants.get(1));
            Restaurant testRestaurant1 = new Restaurant("Fiorino", 4.3);
            testRestaurant1.addDish("Fettucine Alfredo");
            testRestaurant1.addDish("Spaghetti");
            Restaurant testRestaurant2 = new Restaurant("Baobei", 4.5);
            testRestaurant2.addDish("Scallops");
            testRestaurant2.addDish("Lobster Bisque");
            List<Demand> demands = wl.getDemands();
            checkDemand(testRestaurant1, "Salmon", demands.get(0));
            checkDemand(testRestaurant2, "Burger", demands.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
