package model;

import persistence.Writable;
import org.json.JSONObject;

public class Demand implements Writable {
    private String restaurant;
    private String dish;


    //EFFECTS: constructs a demand with an according restaurant and dish
    public Demand(String restaurant, String dish) {
        this.restaurant = restaurant;
        this.dish = dish;
    }

    //EFFECTS: return the restaurant of the demand
    public String getRestaurant() {
        return restaurant;
    }

    //EFFECTS: returns the dish of the command
    public String getDish() {
        return dish;
    }
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("dish", dish);
        json.put("restaurant", restaurant);
        return json;
    }
}
 
