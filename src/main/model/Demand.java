package model;

public class Demand {
    private Restaurant restaurant;
    private Dish dish;


    //constructs a demand with an according restaurant and dish
    public Demand(Restaurant restaurant, Dish dish) {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: sets the restaurant to the input
    public void setRestaurant(Restaurant restaurant) {
        //stub
    }
    //MODIFIES: this
    //EFFECTS: sets the dish that is in demand to the input
    public void setDish(Dish dish) {
        //stub
    }
    //EFFECTS: return the restaurant of the demand
    public Restaurant getRestaurant() {
        Restaurant stubRestaurant = new Restaurant("711", 4.4);
        return stubRestaurant;
    }
    //EFFECTS: returns the dish of the command
    public Dish getDish() {
        Dish dish = new Dish("burger", "a classic burger");
        return dish;
    }
    }
 
