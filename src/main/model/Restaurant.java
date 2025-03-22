package model;

import java.util.ArrayList;
import java.util.List;
import persistence.Writable;
import org.json.JSONObject;

public class Restaurant implements Writable {
    private String name;
    private String rating;
    private List<String> dishes;
    private String picture;
    String cuisine;

    //REQUIRES: 0 <= fiveStarRating <= 5
    //EFFECTS: constructs a restaurant with name, fiveStarRating,
    // and an empty list of Dishes.
    public Restaurant(String name, String rating, String picture, String cuisine) {
        this.name = name;
        this.rating = rating;
        dishes = new ArrayList<>();
        this.picture = picture;
        this.cuisine = cuisine;
    }

    //EFFECTS: returns the rating of the restaurant
    public String getRating()  {
        
        return rating;
    }

    public String getPicture() {
        return this.picture;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getCuisine() {
        return cuisine;
    }
        
    
    //EFFECTS: returns the name of the restaurnat
    public String getName() {
        return name;
    }
    
    //EFFECTS: returns the dishes of the restaurant
    public List<String> getDishes() {
        return dishes;
    }
    
    //MODIFIES: this
    //EFFECTS: sets the rating of the restauurant to rating
    public void setRating(String rating) {
        this.rating = rating;
    }
    
    //MODIFIES: this
    //EFFECTS: sets the name of the restaurant object to the parameter name
    public void setName(String name)  {
        this.name = name;
    }

    //MODIFIES: this
    //EFFECTS: adds a dish to the restaurant objects list of restaurants
    public void addDish(String dish) {
        if (!dishes.contains(dish)) {
            dishes.add(dish);
        }
    }

    //MODIFIES: this
    //EFFECTS sets the dishes to the given input
    public void setDishes(ArrayList<String> dishes) { 
        this.dishes = dishes;
    }

    

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("rating", rating);
        json.put("dishes", dishes);
        return json;
    }

}
