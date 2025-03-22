package UI_Swing;

public class FineDiningRestaurantsWindow extends SuggestedRestaurantsWindow{

    public FineDiningRestaurantsWindow() {
        super("Fine Dining Suggested Restaurants", vanBitesApp.getFineDiningRoom().getRestaurantsSet());
    }

}
