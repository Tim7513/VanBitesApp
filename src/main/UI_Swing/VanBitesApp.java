package UI_Swing;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.*;
import persistence.*;

public class VanBitesApp {

    //NEW JSON RESTAURANTS
    
    public static final String JSON_STORE = "./data/wishlist.json";
    public static final String JSON_JAPANESE_RESTAURANTS_PATH =  "./data/japaneseRestaurants.json";
    public static final String JSON_FINEDINING_RESTAURANTS_PATH = "./data/fineDiningRestaurants";
    public static final String JAPANESE_CATEGORY = "japanese";
    public static final String FINEDINING_CATEGORY = "finedining";

    //NEW Suggested Restaurants stuff
    private SuggestedRestaurantsWorkroom japaneseRestaurants;
    private SuggestedRestaurantsWorkroom fineDiningRestaurants;
    private JsonSuggestedRestaurantsReader jsonSuggestedListReader;
    
    

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;


    // CUISINES
    private Cuisine fineDining;
    private Cuisine casualDiner;
    private Cuisine chineseAmerican;
    private Cuisine japanese;
    // CHINESE RESTAURANTS
    private Restaurant baoBei;
    private Restaurant mott32Vancouver;
    private Restaurant laoCai;
    private Restaurant jadeDynasty;
    // FINE-DINING RESTAURATNS
    private Restaurant alouetteBistro;
    private Restaurant blackAndBlue;
    private Restaurant blueWaterCafe;
    private Restaurant fiveSailsRestaurant;
    // JAPANESE RESTAURANTS
    private Restaurant miku;
    private Restaurant sushiBarMaumi;
    private Restaurant yuwa;
    private Restaurant masayoshi;
    // CASUAL DINER
    private Restaurant theKegSteakHouse;
    private Restaurant fiorino;
    private Restaurant theGreekGastown;
    private Restaurant calabashBistro;

    // DISHES FOR baoBei
    private String friedRice;
    private String braisedPeaShoots;
    // DISHES FOR mott32
    private String dimSum;
    private String pekingDuck;
    // DISHES FOR laoCai
    private String grilledFish;
    private String salmon;
    // DISHES FOR jadeDynasty
    private String lemonChicken;
    private String sizzlingBeef;
    // dishes for alouetteBistro
    private String steakFrites;
    private String frenchOnionSoup;
    // dishes for blackAndBlue
    private String tenderLoin;
    private String stripLoin;
    // dishes for blueWaterCafe
    private String chocolateCake;
    private String oysters;
    // dishes for fiveSailsRestaurant
    private String scallops;
    private String lobsterBisque;
    // dishes for miku
    private String misoSoup;
    private String sashimiPlatter;
    // dishes for sushiBarMaumi
    private String tamago;
    private String sabaMackerel;
    // dishes for yuwa
    private String sockeyeSalmon;
    private String duckUdon;
    // dishes for masayoshi
    private String smokedFish;
    private String bluefinTuna;
    // dishes for theKegSteakHouse
    private String ribEye;
    private String spareRibs;
    // dishes for fiorino
    private String fettucineAlfredo;
    private String spaghetti;
    // dishes for theGreekGastown
    private String souvlakiPlatter;
    private String calamari;
    // dishes for calabashBistro
    private String braisedOxtail;
    private String mangoSalad;

    // FIELD FOR INPUT

    private Scanner input;
    // FIELD FOR FINAL WISHLIST IN APPLICATION
    private WishList wishlist;

    // EFFECTS: runs the VanBites application
    public VanBitesApp() {
        input = new Scanner(System.in);
        wishlist = new WishList();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runVanBites();
    }

    public WishList getWishList() {
        return wishlist;
    }

    // MODIFIES: this
    // EFFECTS: initializes cuisines, restaurants and dishes.
    public void init1() {
        fineDining = new Cuisine("Fine-Dining");
        casualDiner = new Cuisine("Casual-Diner");
        chineseAmerican = new Cuisine("Chinese-American");
        japanese = new Cuisine("Japanese");
        baoBei = new Restaurant("Baobei", "4.5", "", "");
        mott32Vancouver = new Restaurant("Mott 32 Vancouver", "4.4", "", "");
        laoCai = new Restaurant("LaoCai", "3.4", "", "");
        jadeDynasty = new Restaurant("Jade Dynasty", "3.9", "", "");
        alouetteBistro = new Restaurant("Alouette Bistro", "4.2", "", "");
        blackAndBlue = new Restaurant("Black + Blue", "4.1", "","");
        blueWaterCafe = new Restaurant("Blue Water Cafe", "3.7", "", "");
        fiveSailsRestaurant = new Restaurant("Baobei", "4.5", "", "");
        miku = new Restaurant("Miku", "5.0", "", "");
        sushiBarMaumi = new Restaurant("Sushi Bar Maumi", "4.9", "", "");
        yuwa = new Restaurant("Yuwa", "4.5", "", "");
        masayoshi = new Restaurant("Masayoshi", "3.5", "", "");
        theKegSteakHouse = new Restaurant("The Keg SteakHouse", "4.8", "", "");
        fiorino = new Restaurant("Fiorino", "4.3", "", "");
        theGreekGastown = new Restaurant("The Greek Gastown", "4.4", "", "");
        calabashBistro = new Restaurant("Calabash Bistro", "3.8", "", "");
    }

    // MODIFIES: this
    // EFFECTS: initializes cuisines, restaurants and dishes.
    public void init2() {
        friedRice = "Fried Rice";
        braisedPeaShoots = "Braised Pea Shoots";
        dimSum = "Dim Sum";
        pekingDuck = "Peking Duck";
        grilledFish = "Grilled Fish";
        salmon = "Salmon";
        lemonChicken = "Lemon Chicken";
        sizzlingBeef = "Sizzling Beef";
        steakFrites = "Steak Frites";
        frenchOnionSoup = "French Onion Soup";
        tenderLoin = "TenderLoin";
        stripLoin = "StripLoin";
        chocolateCake = "Chocolate Cake";
        oysters = "Oysters";
        scallops = "Scallops";
        lobsterBisque = "Lobster Bisque";
        misoSoup = "Miso Soup";
        sashimiPlatter = "Sashimi Platter";
    }

    // MODIFIES: this, Restaurant
    // EFFECTS: initializes cuisines, restaurants and dishes.
    public void init3() {
        tamago = "Tamago";
        sabaMackerel = "Saba Mackerel";
        sockeyeSalmon = "Sockeye Salmon";
        duckUdon = "Duck Udon";
        smokedFish = "Smoked Fish";
        bluefinTuna = "Bluefin Tuna";
        ribEye = "RibEye";
        spareRibs = "Spare Ribs";
        fettucineAlfredo = "Fettucine Alfredo";
        spaghetti = "Spaghetti";
        souvlakiPlatter = "Souvlaki Platter";
        calamari = "Calamari";
        braisedOxtail = "Braised Oxtail";
        mangoSalad = "Mango Salad";
        // ADDING DISHES TO RESTAURANTS
        baoBei.addDish(friedRice);
        baoBei.addDish(braisedPeaShoots);
        mott32Vancouver.addDish(dimSum);
        mott32Vancouver.addDish(pekingDuck);
        laoCai.addDish(grilledFish);
        laoCai.addDish(salmon);
        jadeDynasty.addDish(lemonChicken);
        jadeDynasty.addDish(sizzlingBeef);
        alouetteBistro.addDish(steakFrites);
    }

    // MODIFIES: this, Restaurant
    // EFFECTS: initializes cuisines, restaurants and dishes.
    public void init4() {
        alouetteBistro.addDish(frenchOnionSoup);
        blackAndBlue.addDish(tenderLoin);
        blackAndBlue.addDish(stripLoin);
        blueWaterCafe.addDish(chocolateCake);
        blueWaterCafe.addDish(oysters);
        fiveSailsRestaurant.addDish(scallops);
        fiveSailsRestaurant.addDish(lobsterBisque);
        miku.addDish(misoSoup);
        miku.addDish(sashimiPlatter);
        sushiBarMaumi.addDish(tamago);
        sushiBarMaumi.addDish(tamago);
        yuwa.addDish(sockeyeSalmon);
        yuwa.addDish(duckUdon);
        masayoshi.addDish(smokedFish);
        masayoshi.addDish(bluefinTuna);
        theKegSteakHouse.addDish(ribEye);
        theKegSteakHouse.addDish(spareRibs);
        fiorino.addDish(fettucineAlfredo);
        fiorino.addDish(spaghetti);
        theGreekGastown.addDish(souvlakiPlatter);
        theGreekGastown.addDish(calamari);
        calabashBistro.addDish(braisedOxtail);
        calabashBistro.addDish(mangoSalad);
    }

    // MODIFIES: this, Cuisine
    // EFFECTS: initializes cuisines, restaurants and dishes.
    public void init5() {
        // ADDING RESTAURANTS TO CUISINES
        fineDining.addRestaurant(alouetteBistro);
        fineDining.addRestaurant(blackAndBlue);
        fineDining.addRestaurant(blueWaterCafe);
        fineDining.addRestaurant(fiveSailsRestaurant);
        chineseAmerican.addRestaurant(baoBei);
        chineseAmerican.addRestaurant(mott32Vancouver);
        chineseAmerican.addRestaurant(laoCai);
        chineseAmerican.addRestaurant(jadeDynasty);
        japanese.addRestaurant(miku);
        japanese.addRestaurant(sushiBarMaumi);
        japanese.addRestaurant(yuwa);
        japanese.addRestaurant(masayoshi);
        casualDiner.addRestaurant(theKegSteakHouse);
        casualDiner.addRestaurant(fiorino);
        casualDiner.addRestaurant(theGreekGastown);
        casualDiner.addRestaurant(calabashBistro);
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void runVanBites() {
        boolean keepGoing = true;
        String command = "";
        init1();
        init2();
        init3();
        init4();
        init5();
        while (keepGoing) {
            showMenu();
            command = input.nextLine().trim();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                handleCommand(command);
            }

        }
        System.out.println("Thanks for using VanBites!");
        System.exit(0);

    }

    public SuggestedRestaurantsWorkroom getJapaneseRoom() {
        return japaneseRestaurants;
    }

    public SuggestedRestaurantsWorkroom getFineDiningRoom() {
        return japaneseRestaurants;
    }

    

    // MODIFIES: this
    // EFFECTS: processes user command
    public void handleCommand(String command) {
        if (command.equals("c")) {
            cuisineOperation();
        } else if (command.equals("w")) {
            wishlistOperation();
        } else if (command.equals("s")) {
            saveWishList();
        } else if (command.equals("l")) {
            loadWishList();
        } else {
            System.out.println("Selection not Valid.");
        }
    }

    // EFFECTS: displays the home menu of options
    public void showMenu() {
        System.out.println();
        System.out.println("Hello! Welcome to the VanBites App!");
        System.out.println();
        System.out.println("\n Select from:");
        System.out.println("\tc -> to choose a cuisine");
        System.out.println("\tw -> view your wishlist of restaurants and demands");
        System.out.println("\ts -> save wishlist to file");
        System.out.println("\tl -> load wishlist from file");
        System.out.println("\tq -> to quit the application");
    }

    // EFFECTS: if user selects to choose something, then bring to
    // cuisine page with the list of cuisines.
    public void cuisineOperation() {
        showCuisines();
        String command = "";
        command = input.nextLine().trim();
        if (command.equals("fd")) {
            specificCuisineOperation(fineDining);
        } else if (command.equals("cd")) {
            specificCuisineOperation(casualDiner);
        } else if (command.equals("ca")) {
            specificCuisineOperation(chineseAmerican);
        } else if (command.equals("j")) {
            specificCuisineOperation(japanese);
        } else if (command.equals("h")) {
            runVanBites();
        } else {
            System.out.println("\nThat isn't an available cuisine!");
            cuisineOperation();
        }

    }

    // EFFECTS: displays the restaurants name, rating, and dishes for a specific
    // cuisine
    public void displayRestaurants(Cuisine cuisine) {
        for (Restaurant r : cuisine.getRestaurants()) {
            System.out.println("- " + r.getName() + " " + r.getRating() + " " + r.getDishes());
        }
    }

    // MODIFIES: this, wishlist
    // EFFECTS: runs the application of adding a restaurant within a cuisine to the
    // wishlist
    public void specificCuisineOperation(Cuisine cuisine) {
        displayRestaurants(cuisine);
        System.out.println("Type in the Restaurant you wish to add to your WishList!");
        System.out.println("\n Or, if you've decided that none of these options work, enter h to go home");
        String command = input.nextLine().trim();
        if (command.equals("h")) {
            runVanBites();
        }
        boolean selected = false;
        for (Restaurant r : cuisine.getRestaurants()) {
            if (command.equals(r.getName())) {
                addToWishlist(r);
                selected = true;
                break;
            }
        }
        handlingUserInputRestaurant(selected, cuisine);
    }

    // MODIFIES: this, wishlist
    // EFFECTS: handling user input of restaurant
    public void handlingUserInputRestaurant(Boolean selected, Cuisine cuisine) {
        if (!selected) {
            System.out.println("\nUnrecognized! Type in the exact restaurant name!");
            System.out.println();
            specificCuisineOperation(cuisine);
        } else if (selected) {
            System.out.println("\nCongratulations! You've added this restaurant to your WishList.");
            System.out.println("\nType h to go home page");
            String command2 = "";
            while (!command2.equals("h")) {
                command2 = input.nextLine().trim();
            }
            runVanBites();
        }
    }

    // MODIFIES: this, wishlist
    // EFFECTS: runs the wishlist application
    public void wishlistOperation() {
        showWishlist();
        specificWishListOperation();
    }

    // MODIFIES: this, wishlist
    // EFFECTS: handles the majority of the user interface in the wishlist
    public void specificWishListOperation() {
        System.out.println("\tr -> remove restaurant from wishlist");
        System.out.println("\trd -> remove demand from wishlist");
        System.out.println("\tavg -> see average rating for entire wishlist");
        System.out.println("\td -> Demand a Dish from any Restaurant");
        System.out.println("\th -> Home Page");
        String command = input.nextLine().trim();
        if (command.equals("r")) {
            removeRestaurantFromWishListOperation();
        } else if (command.equals("rd")) {
            removeDemandOperation();
        } else if (command.equals("d")) {
            demandDishFromRestaurantOperation();
        } else if (command.equals("avg")) {
          
            System.out.println("\nType h to go home page");
            String command2 = "";
            while (!command2.equals("h")) {
                command2 = input.nextLine().trim();
            }
            runVanBites();
        } else if (command.equals("h")) {
            runVanBites();
        }

    }

    // MODIFIES: this, wishlist
    // Does operation for removing a restaurant from a wishlist
    public void removeRestaurantFromWishListOperation() {
        System.out.println("Type the restaurant you want to remove");
        String command0 = "";
        command0 = input.nextLine().trim();
        boolean removed = false;
        for (Restaurant r : wishlist.getRestaurants()) {
            if (command0.equals(r.getName())) {
                wishlist.removeRestaurant(r);
                removed = true;
                break;
            }
        }
        handleUserInputWishList(removed);
    }

    // MODIFIES: this, wishlist
    // EFFECTS: handling wishlist operation for removing a restaurant from the
    // wishlist
    public void handleUserInputWishList(Boolean removed) {
        if (!removed) {
            System.out.println("That's not an existing restaurant! Enter r to try again or h to go home");
            String command2 = "";
            command2 = input.nextLine().trim();
            if (command2.equals("r")) {
                removeRestaurantFromWishListOperation();
            } else if (command2.equals("h")) {
                runVanBites();
            } else {
                System.out.println("You didn't enter anything valid! I'll just send you back to the WishList");
                wishlistOperation();
            }
        } else {
            System.out.println("You've removed that restaurant from the WishList!");
            wishlistOperation();
        }
    }

    // MODIFIES: this, wishlist
    // EFFECTS: does the operation for creating a demand and adding it onto the
    // wishlist
    public void demandDishFromRestaurantOperation() {
        System.out.println("Type in any dish that you want to have!");
        String userDish = input.nextLine().trim();
        System.out.println("What restaurant do you want that dish to be from? It can be from anywhere!");
        String userRestaurantName = input.nextLine().trim();
        System.out.println("Provide a Five-Star Rating for this real OR hypothetical restaurant");
        String userRestaurantRating = input.nextLine().trim();
        Restaurant userRestaurant = new Restaurant(userRestaurantName, userRestaurantRating, "", "");
        demandDish(userDish, userRestaurant);

        System.out.println("Congratulations! You've added a demand to your WishList!");
        displayDemands();
        System.out.println("\n Type h to go to the home page.");
        String command2 = input.nextLine().trim();
        while (!command2.equals("h")) {
            command2 = input.nextLine().trim();
        }
        runVanBites();
    }

    // EFFECTS: displays the options of cuisines
    public void showCuisines() {
        System.out.println("\n Select from:");
        System.out.println("\tfd -> Fine-Dining");
        System.out.println("\tcd -> Casual Diner");
        System.out.println("\tca -> Chinese-American");
        System.out.println("\tj -> Japanese");
        System.out.println("\th -> Home Page");

    }

    // EFFECTS: displays restaurants on a wishlist
    public void displayRestaurantsWishList() {
        System.out.println("Restaurants on WishList:");
        for (Restaurant r : wishlist.getRestaurants()) {
            System.out.println("- " + r.getName());
        }
    }

    // EFFECTSL displays the demands that are on the wishlist
    public void displayDemands() {
        System.out.println("Demands on WishList:");
        for (Demand d : wishlist.getDemands()) {
            System.out.println("- " + d.getDish() + " from " + d.getRestaurant().getName());
        }

    }

    // EFFECTS: displays wishlist of restaurants, and demands
    public void showWishlist() {
        displayRestaurantsWishList();
        displayDemands();

    }

    // MODIFIES: this
    // adds a restaurant to the wishlist
    public void addToWishlist(Restaurant restaurant) {
        if (!wishlist.getRestaurants().contains(restaurant)) {
            wishlist.addRestaurant(restaurant);
        }
    }

    public void removeRestaurantFromWishlist(Restaurant restaurant) {
        wishlist.removeRestaurant(restaurant);
    }

    // MODIFIES: this, wishlist
    // EFFECTS: demands a dish onto the wishlist
    public void demandDish(String dish, Restaurant restaurant) {
        Demand demand = new Demand(restaurant, dish);
        if (!wishlist.getDemands().contains(demand)) {
            wishlist.addDemand(demand);
        }
    }

    // EFFECTS: saves the wishlist to file
    public void saveWishList() {
        try {
            jsonWriter.open();
            jsonWriter.write(wishlist);
            jsonWriter.close();
            System.out.println("Saved your wishlist to file: " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unablee to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads wishlist from file
    public void loadWishList() {
        try {
            wishlist = jsonReader.read();
            System.out.println("Loaded wishlist from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: lets the user remove a specific demand from the wishlist
    public void removeDemandOperation() {
        if (wishlist.getDemands().isEmpty()) {
            System.out.println("No demands to remove!");
            return;
        }

        System.out.println("Here are your demands:");
        for (int i = 0; i < wishlist.getDemands().size(); i++) {
            Demand demand = wishlist.getDemands().get(i);
            System.out.println((i + 1) + ": " + demand.getDish() + " at " + demand.getRestaurant().getName());
        }

        System.out.println("Enter the number of the demand you want to remove:");
        try {
            int choice = Integer.parseInt(input.nextLine().trim());
            if (choice < 1 || choice > wishlist.getDemands().size()) {
                System.out.println("Invalid choice.");
            } else {
                Demand removed = wishlist.getDemands().remove(choice - 1);
                System.out.println("Removed demand: " + removed.getDish() + " at " + removed.getRestaurant().getName());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

}
