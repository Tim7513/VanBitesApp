package model;

public class Demand {
    private Restaurant restaurant;
    private String dish;


    //EFFECTS: constructs a demand with an according restaurant and dish
    public Demand(Restaurant restaurant, String dish) {
        this.restaurant = restaurant;
        this.dish = dish;
    }

    //EFFECTS: return the restaurant of the demand
    public Restaurant getRestaurant() {
        return restaurant;
    }

    //EFFECTS: returns the dish of the command
    public String getDish() {
        return dish;
    }
}
 
