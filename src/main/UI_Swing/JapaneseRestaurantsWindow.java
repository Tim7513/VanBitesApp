package UI_Swing;

public class JapaneseRestaurantsWindow extends SuggestedRestaurantsWindow{

    public JapaneseRestaurantsWindow() {
        super("Japanese Suggested Restaurants", vanBitesApp.getJapaneseRoom().getRestaurantsSet());
    }

}
