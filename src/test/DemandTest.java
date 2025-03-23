import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import model.*;

public class DemandTest {
    private String testDish;
    private String testDish1;
    private Demand testDemand;
    private Restaurant testRestaurant;
    private Restaurant testRestaurant1;

    @BeforeEach
    void setup() {
        testDish = "Sauteed Fish";
        testDish1 = "Macaroni and Cheese";
        testRestaurant = new Restaurant("KFC", "1.5", "", "");
        testRestaurant1 = new Restaurant("Burger King", "1.6", "", "");
        testDemand = new Demand(testRestaurant.getName(), testDish);

    }

    @Test
    void testConstructor() {
        assertEquals(testDish, testDemand.getDish());
        assertEquals(testRestaurant.getName(), testDemand.getRestaurant());
   
}
}
