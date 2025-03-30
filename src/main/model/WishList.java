package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

public class WishList implements Writable {
    private ArrayList<Restaurant> restaurants;
    private ArrayList<Demand> demands;

    // EFFECTS: constructs a Wishlist object with an empty listOfRestaurants
    // and the averageRating set to 0
    public WishList() {
        restaurants = new ArrayList<>();
        demands = new ArrayList<>();

    }

    // MODIFIES: this
    // EFFECTS: adds a restaurant to the wishlist
    public void addRestaurant(Restaurant restaurant) {
        if (!restaurants.contains(restaurant)) {
            restaurants.add(restaurant);
            EventLog.getInstance().logEvent(new Event("Added restaurant: " + restaurant.getName() + " to wishlist"));
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a restaurant from the waitlist
    public void removeRestaurant(Restaurant restaurant) {
        if (restaurants.isEmpty()) {
            // do nothing
        } else {
            restaurants.remove(restaurant);
            EventLog.getInstance()
                    .logEvent(new Event("Removed restaurant: " + restaurant.getName() + " from wishlist"));
        }
    }

    // EFFECTS: returns the list of restaurants associated with the waitlist
    public List<Restaurant> getRestaurants() {
        return restaurants;
    }

    // MODIFIES: this
    // EFFECTS: adds a demand to the wishlist
    public void addDemand(Demand demand) {
        if (!demands.contains(demand)) {
            demands.add(demand);
            EventLog.getInstance().logEvent(
                    new Event("Added demand: " + demand.getDish() + " at " + demand.getRestaurant() + " to wishlist"));
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a demand to the wishlist
    public void removeDemand(Demand demand) {
        if (demands.isEmpty()) {
            // do nothing
        } else {
            demands.remove(demand);
            EventLog.getInstance().logEvent(new Event(
                    "Removed demand: " + demand.getDish() + " at " + demand.getRestaurant() + " from wishlist"));
        }
    }

    // EFFECTS: getting all of the demands on the wishlist.
    public List<Demand> getDemands() {
        return demands;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("restaurants", restaurantsToJson());
        json.put("demands", demandsToJson());
        return json;
    }

    // EFFECTS: returns restaurants in this wishlist as a JSON array
    private JSONArray restaurantsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Restaurant r : restaurants) {
            jsonArray.put(r.toJson());
        }

        return jsonArray;
    }

    // EFFECTS: returns demands in this wishlist as a JSON array
    private JSONArray demandsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Demand d : demands) {
            jsonArray.put(d.toJson());
        }

        return jsonArray;
    }

    public boolean contains(Restaurant r) {
        return restaurants.contains(r);
    }

}
