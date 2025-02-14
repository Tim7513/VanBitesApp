import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import model.*;
public class DemandTest {
    private String testDish;
    private Demand testDemand;
    private Restaurant testRestaurant;
    @BeforeEach
    void setup() {
         String testDish = "Sauteed Fish";
        testRestaurant = new Restaurant("KFC", 1.5);
        testDemand = new Demand(testRestaurant, testDish);

    }
    @Test 
    void testConstructor() {
       assertEquals(testDish,  testDemand.getDish());
       assertEquals(testRestaurant, testDemand.getRestaurant());
    }
    


}
