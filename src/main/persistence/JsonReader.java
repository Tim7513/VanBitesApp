package persistence;
import model.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;


//Represents a reader that reads the users wishlist from JSON data stored in file
public class JsonReader {


    //EFFECTS: constructs reader ot read from source file
    public JsonReader(String source) {
        //stub
    }

    //EFFECTS: read workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public WishList read() throws IOException {
        return new WishList(); //stub
    }

    //EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException { //PRIVATE! MUST USE!
       return ""; //stub
    }

    //EFFECTS: parses workroom from JSON object and returns it
    private WishList parseWishList(JSONObject jsonobject) {
        return new WishList();
    }

    //MODIFIES: wl
    //EFFECTS: parses restaurants from JSON object and adds them to wishlist

    private void addRestaurants(WishList wl, JSONObject jsonObject) {
        //stub
    }

    //MODIFIES: wl
    //EFFECTS: parses Restaurant from JSON object and adds it to wishlist
    private void addRestaurant(WishList wl, JSONObject JsonObject) {
        //stub
    }

    //MODIFIES: wl
    //EFFECTS: parses demands from JSONOPbject and adds them to wishlist
    private void addDemands(WishList wl, JSONObject jsonObject) {
        //stub
    }
    
    //MODIFIES: wl
    //EFFECTS: parses demand from JSONObject and adds it to wishlist
    private void addDemand(WishList wl, JSONObject jsonObject) {
        //stub
    }

}



