package persistence;

import model.*;

import java.io.IOException;

import org.json.JSONObject;

public class JsonSuggestedRestaurantsReader extends JsonReader {


     public JsonSuggestedRestaurantsReader(String source) {
             super(source);
         }
     
         // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public SuggestedRestaurantsWorkroom read(String source) throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWorkRoom(jsonObject);
    }

    // EFFECTS: parses workroom from JSON object and returns it
    protected SuggestedRestaurantsWorkroom parseWorkRoom(JSONObject jsonObject) {
        SuggestedRestaurantsWorkroom wr = new SuggestedRestaurantsWorkroom();
        addRestaurants(wr, jsonObject);
        return wr;
    }
}
