package model;
import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String name;
    private double rating;
    private ArrayList<String> dishes;

    //REQUIRES: name length > 0, 0 <= fiveStarRating <= 5
    //EFFECTS: constructs a restaurant with name, fiveStarRating,
    // and an empty list of Dishes.
    public Restaurant(String name, double rating) {
        //stub
    }

    //EFFECTS: returns the rating of the restaurant
    public float getRating()  {
        //stub
        return 0;
    }
        
    
    //EFFECTS: returns the name of the restaurnat
    public String getName() {
        //stub
        return "";
    }
    public List<String> getDishes() {
        ArrayList<String> stubList = new ArrayList<>();
        return stubList;
    }
    //EFFECTS: sets the rating of the restauurant to rating
    public void setRating(double rating) {
        //stub
    }
    public void setName(String name)  {
        //stub
    }
    public void addDish(String dish1) {
        //stub
    }

}
