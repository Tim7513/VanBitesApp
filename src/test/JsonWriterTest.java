import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest  extends JsonTest{

    @Test
    public void testWriterInvalidFile() {
    try {
        WishList wl = new WishList();
        JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
        //WHAT DOES THIS DO?
        writer.open();
        fail("IOException was expected");
    } catch (IOException e) {
        //pass
    }

    }

    @Test
    public void testWriterEmptyWishList() {
        try {
            WishList wl = new WishList();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyWishList.json");
            //WHAT DOES THIS DO?
            writer.open();
            writer.write(wl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyWishList.json");
            wl = reader.read();
            List<Restaurant> testList = new ArrayList<>();
            assertEquals(testList, wl.getRestaurants());
            List<Demand> testList1 = new ArrayList<>();
            assertEquals(testList1, wl.getDemands());
        } catch (IOException e) {
            fail("The Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterGeneralWishList() {
        try {
            WishList wl = new WishList();
            Restaurant testRestaurant1 = new Restaurant("Fiorino", 4.3);
            testRestaurant1.addDish("Fettucine Alfredo");
            testRestaurant1.addDish("Spaghetti");
            Restaurant testRestaurant2 = new Restaurant("Baobei", 4.5);
            testRestaurant2.addDish("Scallops");
            testRestaurant2.addDish("Lobster Bisque");
            Demand demand = new Demand(testRestaurant1, "Spaghetti");
            Demand demand1 = new Demand(testRestaurant2, "Scallops");
            wl.addRestaurant(testRestaurant1);
            wl.addRestaurant(testRestaurant2);
            wl.addDemand(demand);
            wl.addDemand(demand1);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralWishList.json");
            writer.open();
            writer.write(wl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWishList.json");
            wl = reader.read();
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(2, restaurants.size());

            //Check that the correct dishes are associated with each restaurant
            List<String> testList = new ArrayList<>();
            testList.add("Scallops");
            testList.add("Lobster Bisque");

            
            List<String> testList1 = new ArrayList<>();
            testList1.add("Fettucine Alfredo");
            testList1.add("Spaghetti");


            checkRestaurant("Baobei", 4.5, testList, restaurants.get(0));
            checkRestaurant("Fiorino", 4.3, testList1, restaurants.get(1));
            List<Demand> demands = wl.getDemands();
            assertEquals(2, demands.size());


            checkDemand(testRestaurant1, "Salmon", demands.get(0));
            checkDemand(testRestaurant2, "Burger", demands.get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
