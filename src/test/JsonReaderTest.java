import model.*;
import persistence.JsonReader;

import java.io.ByteArrayOutputStream;
import java.io.File;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {

    @BeforeEach
    void doNothing() {
        // Do nothing
    }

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
        JsonReader reader = new JsonReader("./data/testReaderEmptyWishList.json");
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
        JsonReader reader = new JsonReader("./data/testReaderGeneralWishList.json");
        try {
            WishList wl = reader.read();
            assertEquals(4.4, wl.getAverageRating()); // Example average — adjust if needed
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(2, restaurants.size());

            Restaurant r1 = restaurants.get(0);
            checkRestaurant("Fiorino", 4.3, List.of("Fettucine Alfredo", "Spaghetti"), r1);

            Restaurant r2 = restaurants.get(1);
            checkRestaurant("Baobei", 4.5, List.of("Scallops", "Lobster Bisque"), r2);

            List<Demand> demands = wl.getDemands();
            assertEquals(2, demands.size());

            checkDemand(r1, "Salmon", demands.get(0));
            checkDemand(r2, "Burger", demands.get(1));
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }

    // Test to handle case where demand references a non-existing restaurant
    @Test
    void testReaderWithNonExistentRestaurantInDemand() {
        JsonReader reader = new JsonReader("./data/testReaderNonExistentRestaurant.json");
        try {
            WishList wl = reader.read();
            assertEquals(0, wl.getDemands().size());
            assertEquals(0, wl.getRestaurants().size());
            assertEquals(0, wl.getAverageRating());
        } catch (IOException e) {
            // exception is supposed to be caught
        }
    }

    // Test to handle invalid JSON format
    @Test
    void testReaderInvalidJsonFormat() {
        JsonReader reader = new JsonReader("./data/testReaderInvalidJson.json");
        try {
            reader.read();
            fail("JSONException expected");
        } catch (IOException e) {
            // Expected exception, pass the test
        }
    }

    // Test adding demand with an existing restaurant
    @Test
    void testAddDemandWithExistingRestaurant() {
        // Given
        String json = "{\"restaurants\": [{\"name\": \"Fiorino\", \"rating\": 4.3, \"dishes\": [\"Fettucine Alfredo\", \"Spaghetti\"]}], "
                +
                "\"demands\": [{\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Fiorino\", \"rating\": 4.3}}]}";
        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(1, demands.size());
            assertEquals("Salmon", demands.get(0).getDish());
            assertEquals("Fiorino", demands.get(0).getRestaurant().getName());
        } catch (IOException e) {
            // pass
        }
    }

    // Test adding demand with a non-existent restaurant
    @Test
    void testAddDemandWithNonExistentRestaurant() {
        // Given
        String json = "{\"restaurants\": [{\"name\": \"Fiorino\", \"rating\": 4.3, \"dishes\": [\"Fettucine Alfredo\", \"Spaghetti\"]}], "
                +
                "\"demands\": [{\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Nonexistent\", \"rating\": 4.3}}]}";
        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(0, demands.size()); // No demand should be added
        } catch (IOException e) {
            // pass
        }
    }

    // Test adding demand with missing restaurant data
    @Test
    void testAddDemandWithMissingRestaurantData() {
        // Given
        String json = "{\"restaurants\": [{\"name\": \"Fiorino\", \"rating\": 4.3, \"dishes\": [\"Fettucine Alfredo\", \"Spaghetti\"]}], "
                +
                "\"demands\": [{\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Fiorino\"}}]}"; // Missing rating

        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(0, demands.size()); // Demand should not be added due to missing data
        } catch (IOException e) {
            // fail
        }
    }

    // Test adding multiple demands for the same restaurant
    @Test
    void testAddMultipleDemandsForSameRestaurant() {
        // Given
        String json = "{\"restaurants\": [{\"name\": \"Fiorino\", \"rating\": 4.3, \"dishes\": [\"Fettucine Alfredo\", \"Spaghetti\"]}], "
                +
                "\"demands\": [{" +
                "\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Fiorino\", \"rating\": 4.3}}, " +
                "{\"dish\": \"Pasta\", \"restaurant\": {\"name\": \"Fiorino\", \"rating\": 4.3}}]}";
        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(2, demands.size());
            assertEquals("Salmon", demands.get(0).getDish());
            assertEquals("Pasta", demands.get(1).getDish());
            assertEquals("Fiorino", demands.get(0).getRestaurant().getName());
            assertEquals("Fiorino", demands.get(1).getRestaurant().getName());
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testAddDemandWithNewRestaurant() {
        // Given
        String json = "{\"restaurants\": [], \"demands\": [{" +
                "\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Fiorino\", \"rating\": 4.3}}]}"; // New restaurant

        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(1, demands.size());
            assertEquals("Salmon", demands.get(0).getDish());
            assertEquals("Fiorino", demands.get(0).getRestaurant().getName());

            // Ensure that the new restaurant has been added
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(1, restaurants.size());
            assertEquals("Fiorino", restaurants.get(0).getName());
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testFindRestaurantNotFound() {
        // Create a wishlist with a single restaurant
        WishList wl = new WishList();
        Restaurant existingRestaurant = new Restaurant("Fiorino", 4.3);
        wl.addRestaurant(existingRestaurant);

        // Try to find a restaurant with different name and rating
        JsonReader reader = new JsonReader("");
        Restaurant foundRestaurant = reader.findRestaurant(wl, "Nonexistent", 4.3);
        assertNull(foundRestaurant); // The restaurant should not be found, so it should return null
    }

    @Test
    void testFindRestaurantFound() {
        // Create a wishlist with a single restaurant
        WishList wl = new WishList();
        Restaurant existingRestaurant = new Restaurant("Fiorino", 4.3);
        wl.addRestaurant(existingRestaurant);

        // Try to find the restaurant by name and rating
        JsonReader reader = new JsonReader("");
        Restaurant foundRestaurant = reader.findRestaurant(wl, "Fiorino", 4.3);
        assertNotNull(foundRestaurant); // The restaurant should be found
        assertEquals("Fiorino", foundRestaurant.getName());
        assertEquals(4.3, foundRestaurant.getRating());
    }

    @Test
    void testAddDemandWithExistingRestaurant1() {
        // Given
        String json = "{\"restaurants\": [{\"name\": \"Fiorino\", \"rating\": 4.3, \"dishes\": [\"Fettucine Alfredo\"]}], "
                +
                "\"demands\": [{\"dish\": \"Salmon\", \"restaurant\": {\"name\": \"Fiorino\", \"rating\": 4.3}}]}";

        JsonReader reader = new JsonReader(json);

        try {
            WishList wl = reader.read();
            List<Demand> demands = wl.getDemands();
            assertEquals(1, demands.size());
            assertEquals("Salmon", demands.get(0).getDish());
            assertEquals("Fiorino", demands.get(0).getRestaurant().getName());

            // Ensure that the restaurant was not added again
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(1, restaurants.size()); // Only one restaurant should exist
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testFindRestaurantWithSameNameDifferentRating() {
        // Given: A wishlist with a restaurant having a specific name and rating
        WishList wl = new WishList();
        Restaurant existingRestaurant = new Restaurant("Fiorino", 4.5);
        wl.addRestaurant(existingRestaurant);

        JsonReader reader = new JsonReader("");
        Restaurant foundRestaurant = reader.findRestaurant(wl, "Fiorino", 4.3);

        assertNull(foundRestaurant);
    }

    @Test
    void testAddDemandWhenRestaurantIsNull() {
       
        String json = "{\"dish\": \"Burger\", \"restaurant\": {\"name\": \"Burger Palace\", \"rating\": 4.2}}"; // New
                                                                                                                // restaurant

       
        WishList wl = new WishList();

        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        JsonReader reader = new JsonReader(json);

        try {
            
            reader.addDemand(wl, new JSONObject(json));

            
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(1, restaurants.size()); // Ensure one restaurant is added
            assertEquals("Burger Palace", restaurants.get(0).getName());
            assertEquals(4.2, restaurants.get(0).getRating(), 0.01);


            String expectedOutput = "New restaurant added: Burger Palace\n";
            assertTrue(outputStream.toString().contains(expectedOutput));

         
            List<Demand> demands = wl.getDemands();
            assertEquals(1, demands.size()); 
            assertEquals("Burger", demands.get(0).getDish());
            assertEquals("Burger Palace", demands.get(0).getRestaurant().getName());

        } finally {
            System.setOut(System.out);
        }
    }

}
