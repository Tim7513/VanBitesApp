package model;
import java.util.ArrayList;
import java.util.List;

public class Cuisine {
    private String name;
    private ArrayList<Restaurant> restaurants;

    //REQUIRES: name length > 0
    //EFFECTS: constructs a cuisine object with name,
    // and a empty list of restaurants
    public Cuisine(String name) {
        //stub
    }
    //EFFECTS: returns name of cuisine
    public String getName() {
        //stub
        return "";
    }
    //EFFECTS: returns list of restaurant associated with cuisine
    public List<Restaurant> getRestaurants() {
        //stub
        ArrayList<Restaurant> stubList = new ArrayList<>();
        return stubList;
    }
    //MODIFIES:this
    //EFFECTS: changes Cuisine name to name
    public void setName(String name) {
        //stub
    }
    //MODIFIES:this
    //EFFECTS: adds a Restaurant to the Cuisine, if the Cuisine
    //does not already have the restaurant.
    public void addRestaurant(Restaurant restaurant) {
        //stub

    }

}
