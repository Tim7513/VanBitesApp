package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import persistence.Writable;

public class Cuisine implements Writable {
    private String name;
    private ArrayList<Restaurant> restaurants;

    // REQUIRES: name length > 0
    // EFFECTS: constructs a cuisine object with name,
    // and a empty list of restaurants
    public Cuisine(String name) {
        this.name = name;
        restaurants = new ArrayList<>();
    }

    // EFFECTS: returns name of cuisine
    public String getName() {
        return name;
    }

    // EFFECTS: returns list of restaurant associated with cuisine
    public List<Restaurant> getRestaurants() {
        return restaurants;
    }

    // MODIFIES: this
    // EFFECTS: changes Cuisine name to name
    public void setName(String name) {
        this.name = name;
    }

    // MODIFIES:this
    // EFFECTS: adds a Restaurant to the Cuisine, if the Cuisine
    // does not already have the restaurant.
    public void addRestaurant(Restaurant restaurant) {
        if (!restaurants.contains(restaurant)) {
            restaurants.add(restaurant);
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("restaurants", restaurants);
        return json;
    }

}
