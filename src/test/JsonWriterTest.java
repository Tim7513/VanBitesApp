import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {

    private static final String TEST_FILE = "./data/testWriter.json";
    private static final String INVALID_FILE = "./data/my\0illegal:fileName.json";
    private JsonWriter writer;

    @BeforeEach
    void setUp() {
        // Initialize JsonWriter with valid file path for common test case
        writer = new JsonWriter(TEST_FILE);
    }

    // Test writing to a file with an invalid file path
    @Test
    public void testWriterInvalidFile() {
        try {
            WishList wl = new WishList();
            JsonWriter invalidWriter = new JsonWriter(INVALID_FILE);
            invalidWriter.open();
            fail("IOException was expected due to illegal file name");
        } catch (IOException e) {
            // Expected exception, pass the test
        }
    }

    // Test writing an empty wishlist to file
    @Test
    public void testWriterEmptyWishList() {
        try {
            WishList wl = new WishList();
            writer.open();
            writer.write(wl);
            writer.close();

            JsonReader reader = new JsonReader(TEST_FILE);
            wl = reader.read();

            List<Restaurant> testList = new ArrayList<>();
            assertEquals(testList, wl.getRestaurants());
            List<Demand> testList1 = new ArrayList<>();
            assertEquals(testList1, wl.getDemands());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    // Test writing a general wishlist to file
    @Test
    public void testWriterGeneralWishList() {
        try {
            WishList wl = new WishList();
            Restaurant r1 = new Restaurant("Fiorino", 4.3);
            r1.addDish("Fettucine Alfredo");
            r1.addDish("Spaghetti");

            Restaurant r2 = new Restaurant("Baobei", 4.5);
            r2.addDish("Scallops");
            r2.addDish("Lobster Bisque");

            wl.addRestaurant(r1);
            wl.addRestaurant(r2);
            wl.addDemand(new Demand(r1, "Spaghetti"));
            wl.addDemand(new Demand(r2, "Scallops"));

            writer.open();
            writer.write(wl);
            writer.close();

            JsonReader reader = new JsonReader(TEST_FILE);
            wl = reader.read();

            assertEquals(4.4, wl.getAverageRating());  // Check if the average rating is correctly calculated
            List<Restaurant> restaurants = wl.getRestaurants();
            assertEquals(2, restaurants.size());  // Check if the correct number of restaurants are added

            checkRestaurant("Fiorino", 4.3, List.of("Fettucine Alfredo", "Spaghetti"), restaurants.get(0));
            checkRestaurant("Baobei", 4.5, List.of("Scallops", "Lobster Bisque"), restaurants.get(1));

            List<Demand> demands = wl.getDemands();
            assertEquals(2, demands.size());  // Check if the correct number of demands are added

            checkDemand(r1, "Spaghetti", demands.get(0));
            checkDemand(r2, "Scallops", demands.get(1));

        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    // Test handling of file creation in non-existing directories
    @Test
    public void testWriterNonExistingDirectory() {
        try {
            String nonExistingDirPath = "./nonExistingDir/testWriter.json";
            JsonWriter writerWithNonExistingDir = new JsonWriter(nonExistingDirPath);
            writerWithNonExistingDir.open();
            writerWithNonExistingDir.close();
            fail("IOException was expected for non-existing directory path");
        } catch (IOException e) {
            // Expected exception, pass the test
        }
    }

    // Test writer with valid file and check for file creation
    @Test
    public void testWriterCreatesFile() {
        try {
            File testFile = new File(TEST_FILE);
            if (testFile.exists()) {
                testFile.delete();
            }

            WishList wl = new WishList();
            wl.addRestaurant(new Restaurant("Test Restaurant", 4.2));
            wl.addDemand(new Demand(wl.getRestaurants().get(0), "Test Dish"));

            writer.open();
            writer.write(wl);
            writer.close();

            assertTrue(testFile.exists(), "File should be created after write operation");

        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }
}
