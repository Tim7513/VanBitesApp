package model;

public class Demand {
    private Restaurant restaurant;
    private String dish;


    //constructs a demand with an according restaurant and dish
    public Demand(Restaurant restaurant, String dish) {
        this.restaurant = restaurant;
        this.dish = dish;
    }
    //MODIFIES: this
    //EFFECTS: sets the restaurant to the input
    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
    //MODIFIES: this
    //EFFECTS: sets the dish that is in demand to the input
    public void setDish(String dish) {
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
 
