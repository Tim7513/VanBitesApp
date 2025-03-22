package persistence;

import model.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

//Represents a reader that reads the users wishlist from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: read workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public WishList read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWishList(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    protected String readFile(String source) throws IOException { // PRIVATE! MUST USE!
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses workroom from JSON object and returns it
    private WishList parseWishList(JSONObject jsonObject) {
        WishList wl = new WishList();
        addRestaurants(wl, jsonObject); 
        addDemands(wl, jsonObject); 
        return wl;

    }

    // MODIFIES: wl
    // EFFECTS: parses restaurants from JSON object and adds them to wishlist
    protected void addRestaurants(Object wl, JSONObject jsonObject) {
            JSONArray jsonArray = jsonObject.getJSONArray("restaurants");
            for (Object json : jsonArray) {
                JSONObject nextRestaurant = (JSONObject) json;
                addRestaurant(wl, nextRestaurant);
        }
    }

    // MODIFIES: wl
    // EFFECTS: parses Restaurant from JSONObject and adds it to wishlist
    private void addRestaurant(Object wr, JSONObject jsonObject) {
            String name = jsonObject.getString("name");
            String rating = jsonObject.getString("rating");
            JSONArray dishes = jsonObject.getJSONArray("dishes");
            Restaurant restaurant = new Restaurant(name, rating, "", "");
            ArrayList<String> arrayList = new ArrayList<>();
            for (int i = 0; i < dishes.length(); i++) {
                arrayList.add(dishes.getString(i)); // Extract and add each string
            }
            restaurant.setDishes(arrayList);
            ((WishList) wr).addRestaurant(restaurant);

    }

    // MODIFIES: wl
    // EFFECTS: parses demands from JSONOPbject and adds them to wishlist
    private void addDemands(WishList wl, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("demands");
        for (Object json : jsonArray) {
            JSONObject nextDemand = (JSONObject) json;
            addDemand(wl, nextDemand);
        }
    }

    // MODIFIES: wl
    // EFFECTS: parses demand from JSONObject and adds it to wishlist
    public void addDemand(WishList wl, JSONObject jsonObject) {
        String dish = jsonObject.getString("dish");
        JSONObject restaurantJson = jsonObject.getJSONObject("restaurant");
        String name = restaurantJson.getString("name");
        String rating = restaurantJson.getString("rating");

        Restaurant restaurant = findRestaurant(wl, name, rating);

        if (restaurant == null) {
            restaurant = new Restaurant(name, rating, "", "");
            wl.addRestaurant(restaurant); // Add new restaurant to the wishlist
            System.out.println("New restaurant added: " + name);
        }

        Demand demand = new Demand(restaurant, dish);
        wl.addDemand(demand);
        System.out.println("Demand added: " + dish + " at " + name);
    }

    // EFFECTS: finds and returns the matching restaurant in wl, or null if not
    // found
    public Restaurant findRestaurant(WishList wl, String name, String rating) {
        for (Restaurant r : wl.getRestaurants()) {
            if (r.getName().equals(name) && r.getRating() == rating) {
                return r;
            }
        }
        return null;
    }
}
