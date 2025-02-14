import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.*;
import static org.junit.jupiter.api.Assertions.*;

public class DishTest {
    private Dish testDish;

    @BeforeEach
    void setup() {
        testDish = new Dish("Spaghetti", "Long pasta cooked in a marinara sauce served with parmesan cheese");
    }
    void testConstructor() {
        assertEquals("Spaghetti", testDish.getName());
        assertEquals("Long pasta cooked in a marinara sauce served with parmesan cheese", testDish.getDescription());
    }
}
