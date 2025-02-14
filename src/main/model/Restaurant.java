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
        this.name = name;
        this.rating = rating;
        dishes = new ArrayList<>();
    }

    //EFFECTS: returns the rating of the restaurant
    public double getRating()  {
        
        return rating;
    }
        
    
    //EFFECTS: returns the name of the restaurnat
    public String getName() {
        return name;
    }
    public List<String> getDishes() {
       return dishes;
    }
    //EFFECTS: sets the rating of the restauurant to rating
    public void setRating(double rating) {
        this.rating = rating;
    }
    public void setName(String name)  {
        this.name = name;
    }
    public void addDish(String dish) {
        if (!dishes.contains(dish)) {
            dishes.add(dish);
        }
    }

}
