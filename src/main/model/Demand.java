package model;

public class Demand {
    private Restaurant restaurant;
    private String dish;


    //constructs a demand with an according restaurant and dish
    public Demand(Restaurant restaurant, String dish) {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: sets the restaurant to the input
    public void setRestaurant(Restaurant restaurant) {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: sets the dish that is in demand to the input
    public void setDish(String dish) {
        //stub
    }
    //EFFECTS: return the restaurant of the demand
    public Restaurant getRestaurant() {
        Restaurant stubRestaurant = new Restaurant("711", 4.4);
        return stubRestaurant;
    }
    //EFFECTS: returns the dish of the command
    public String getDish() {
       return "";
    }
    }
 
