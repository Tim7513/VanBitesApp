package model;

import java.util.List;
import java.util.ArrayList;
public class WishList {
    private ArrayList<Restaurant> listOfRestaurants;
    private double averageRating;
    private ArrayList<Demand> demands;
    
    //EFFECTS: constructs a Wishlist object with an empty listOfRestaurants
    //and the averageRating set to 0
    public WishList() {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: adds a restaurant to the wishlist
    public void addRestaurant(Restaurant restaurant) {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: removes a restaurant from the waitlist
    public void removeRestaurant(Restaurant restaurant) {
        //stub 
    }
    //EFFECTS: returns the list of restaurants associated with the waitlist
    public List<Restaurant> getRestaurants() {  
        ArrayList<Restaurant> stubList = new ArrayList<>();
        return stubList;
    }
    //MODIFIES: this
    //EFFECTS: adds a demand to the wishlist
    public void addDemand() {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: removes a demand to the wishlist
    public void removeDemand() {
        //stub
    }
    public double getAverageRating() {
        return 1.0;
    }
    public List<Demand> getDemands() {
        List<Demand> stubList = new ArrayList<>();
        return stubList;
       
    }
}   
