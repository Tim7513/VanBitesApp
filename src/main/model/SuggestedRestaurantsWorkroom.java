package model;

// This class represents a set of places in teh program. This set can be used in presenting the suggested places
// to visit because it is easiser and faster to search through

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.HashSet;


public class SuggestedRestaurantsWorkroom implements Writable{

    private HashSet<Restaurant> restaurantsSet;

    // EFFECTS: constructs workroom with an empty set of places
    public SuggestedRestaurantsWorkroom() {
        restaurantsSet = new HashSet<Restaurant>();

    }

    // MODIFIES: this
    // EFFECTS: add place to this set workroom
    public void add(Restaurant r) {
        restaurantsSet.add(r);
    }

    // MODIFIES: this
    // EFFECTS: remove place from this set workroom
    public void remove(Restaurant r) {
        restaurantsSet.remove(r);
    }

    // EFFECTS: returns true if it contains the place
    // and false otherwise
    public boolean contains(Restaurant r) {
        for (Restaurant m: restaurantsSet) {
            if (checkEquals(m, r)) {
                return true;
            }
        }
        return false;
    }

    // EFFECTS: checks if two place objects are the same
    public boolean checkEquals(Restaurant first, Restaurant second) {
        return first.getName().equals(second.getName())
                && first.getDishes().equals(second.getDishes())
                && first.getCuisine().equals(second.getCuisine())
                && first.getRating().equals(second.getRating());
    }

    // EFFECTS: returns the number of places in the Set
    public int getSize() {
        return restaurantsSet.size();
    }

    // EFFECTS: returns the set of restaurants in this workroom
    public HashSet<Restaurant> getRestaurantsSet() {
        return restaurantsSet;
    }


    // EFFECTS: writes a json object with the given data
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("places", placesToJson());
        return json;
    }

    // EFFECTS: returns places in this workroom as a JSON array
    private JSONArray placesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Restaurant r : restaurantsSet) {
            jsonArray.put(r.toJson());
        }
        return jsonArray;
    }

    public void addRestaurant(Restaurant restaurant) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addRestaurant'");
    }


}
