package UI;

import model.*;
import persistence.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;


public class RestaurantApp extends JFrame{
    private static final String JSON_STORE = "./data/wishlist.json";
    
    private WishList wishList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    
    private JFrame mainFrame;
    
    // Cuisines
    private Cuisine japaneseCuisine;
    private Cuisine fineDiningCuisine;
    
    
    //EFFECTS: constructs the restaurant app
    public RestaurantApp() {
        initializeFields();
        initializeMainFrame();
        loadRestaurantData();
        offerLoadWishlist();
        displayMainMenu();
    }
    
    //MODIFIES: this
    //EFFECTS: initializes cuisines as well as JSONObjects
    private void initializeFields() {
        wishList = new WishList();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        
        // Initialize cuisines
        japaneseCuisine = new Cuisine("Japanese");
        fineDiningCuisine = new Cuisine("Fine Dining");
    }
    
    //MODIFIES: this
    //EFFECTS: initializes the main frame of this app
    private void initializeMainFrame() {
        mainFrame = new JFrame("Welcome to VanBites!");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLocationRelativeTo(null);
    }
    
    //MODIFIES: this
    //EFFECTS: creates a pop-up that asks the user whether or not they want to load their previous wishlist.
    private void offerLoadWishlist() {
        int result = JOptionPane.showConfirmDialog(
                mainFrame,
                "Would you like to load your previous wishlist?",
                "Load Wishlist",
                JOptionPane.YES_NO_OPTION);
                
        if (result == JOptionPane.YES_OPTION) {
            loadWishList();
        }
    }
    
    //MODIFIES: this
    //EFFECTS: initializing all of the initial restaurant data.
    private void loadRestaurantData() {
        // Japanese restaurants
        Restaurant sushiMaumi = new Restaurant("Sushi Bar Maumi", "5", "sushiBarMaumi.jpg", "Japanese");
        sushiMaumi.addDish("Omakase");
        sushiMaumi.addDish("Uni Nigiri");
        
        Restaurant miku = new Restaurant("Miku", "4.5", "mikuImage.jpg", "Japanese");
        miku.addDish("Aburi Salmon Oshi");
        miku.addDish("Ebi Oshi");
        
        Restaurant masayoshi = new Restaurant("Masayoshi", "4.8", "masayoshiImage.jpg", "Japanese");
        masayoshi.addDish("Kaiseki");
        masayoshi.addDish("Chef's Selection Sushi");
        
        Restaurant yuwa = new Restaurant("Yuwa Japanese Cuisine", "4.6", "yuwaImage.jpg", "Japanese");
        yuwa.addDish("Tempura");
        yuwa.addDish("Seafood Hot Pot");
        
        japaneseCuisine.addRestaurant(sushiMaumi);
        japaneseCuisine.addRestaurant(miku);
        japaneseCuisine.addRestaurant(masayoshi);
        japaneseCuisine.addRestaurant(yuwa);
        
        // Fine dining restaurants
        Restaurant fiveSails = new Restaurant("Five Sails", "4.7", "fivesailsRestaurantImage.jpg", "Fine Dining");
        fiveSails.addDish("Foie Gras");
        fiveSails.addDish("Seafood Tower");
        
        Restaurant blackAndBlue = new Restaurant("Black+Blue", "4.4", "blackAndBlueImage.jpg", "Fine Dining");
        blackAndBlue.addDish("Wagyu Steak");
        blackAndBlue.addDish("Seafood Platter");
        
        Restaurant blueWaterCafe = new Restaurant("Blue Water Cafe", "4.6", "blueWaterCafeImage.jpg", "Fine Dining");
        blueWaterCafe.addDish("Seafood Tower");
        blueWaterCafe.addDish("Sablefish");
        
        Restaurant alouetteBistro = new Restaurant("L'Alouette Bistro", "4.9", "alouetteBistroImage.jpg", "Fine Dining");
        alouetteBistro.addDish("Duck Confit");
        alouetteBistro.addDish("Beef Tartare");
        
        fineDiningCuisine.addRestaurant(fiveSails);
        fineDiningCuisine.addRestaurant(blackAndBlue);
        fineDiningCuisine.addRestaurant(blueWaterCafe);
        fineDiningCuisine.addRestaurant(alouetteBistro);
    }
    
    //MODIFIES: this
    //EFFECTS: constructing the panel that makes the home page
    private void displayMainMenu() {
        mainFrame.getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Vancouver Restaurant Guide");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        JButton japaneseButton = new JButton("Japanese Restaurants");
        JButton fineDiningButton = new JButton("Fine-Dining Restaurants");
        JButton wishlistButton = new JButton("My Wishlist");
        JButton demandButton = new JButton("Add an arbitrary demand");
        JButton quitButton = new JButton("Quit");
        
        // Make buttons larger and more visually appealing
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        japaneseButton.setFont(buttonFont);
        fineDiningButton.setFont(buttonFont);
        wishlistButton.setFont(buttonFont);
        demandButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);
        
        // Add some padding to buttons
        Dimension buttonSize = new Dimension(300, 60);
        japaneseButton.setPreferredSize(buttonSize);
        fineDiningButton.setPreferredSize(buttonSize);
        wishlistButton.setPreferredSize(buttonSize);
        demandButton.setPreferredSize(buttonSize);
        quitButton.setPreferredSize(buttonSize);
        
        japaneseButton.addActionListener(e -> showCuisineRestaurants(japaneseCuisine));
        fineDiningButton.addActionListener(e -> showCuisineRestaurants(fineDiningCuisine));
        wishlistButton.addActionListener(e -> showWishlist());
        demandButton.addActionListener(e -> showDemandInterface());
        quitButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    mainFrame,
                    "Would you like to save your wishlist before quitting?",
                    "Save Wishlist",
                    JOptionPane.YES_NO_CANCEL_OPTION);
                    
            if (result == JOptionPane.YES_OPTION) {
                saveWishList();
                System.exit(0);
            } else if (result == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        });
        
        buttonPanel.add(japaneseButton);
        buttonPanel.add(fineDiningButton);
        buttonPanel.add(wishlistButton);
        buttonPanel.add(demandButton);
        buttonPanel.add(quitButton);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        mainFrame.setVisible(true);
    }

    //Show the user interface for generating an arbitrary cuisine
    private void showDemandInterface() {
        
        mainFrame.getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel titleLabel = new JLabel("Add an arbitrary demand!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);

       
        //Create panel for first field (dish)
        JPanel dishPanel = new JPanel();
        dishPanel.setLayout(new BoxLayout(dishPanel, BoxLayout.Y_AXIS));
        dishPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Creating the label for the dish panel
        JLabel dishLabel = new JLabel("Enter what dish you want!");
        dishLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        dishLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        //Creating the text field for the dish panel
        JTextField dishField = new JTextField(20);
        dishField.setMaximumSize(new Dimension(Integer.MAX_VALUE, dishField.getPreferredSize().height));

        //Initializing the panel
        dishPanel.add(dishLabel);
        dishPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        dishPanel.add(dishField);


        //Creating and configuring panel for the second field (restaurant)
        JPanel restaurantPanel = new JPanel();
        restaurantPanel.setLayout(new BoxLayout(restaurantPanel, BoxLayout.Y_AXIS));
        restaurantPanel.setAlignmentX(Component.LEFT_ALIGNMENT);


        //Creating the label for the restaurant panel
        JLabel restaurantLabel = new JLabel("What restaurant do you want it to be from?");
        restaurantLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        restaurantLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        //Initializing the text field
        JTextField restaurantField = new JTextField(20);
        restaurantField.setMaximumSize(new Dimension(Integer.MAX_VALUE, restaurantField.getPreferredSize().height));

        //Adding the fields to the panel
        restaurantPanel.add(restaurantLabel);
        restaurantPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        restaurantPanel.add(restaurantField);
     
        // Back Button Panel
        JPanel backPanel = new JPanel();
        backPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addToWishListBtn = new JButton("Add to Wishlist");
        addToWishListBtn.addActionListener(e -> {
            // Create a Demand with restaurant name and dish name
            if (dishField.getText().trim().isEmpty() || restaurantField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, 
                    "Please enter both dish and restaurant name!",
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Demand demand = new Demand(restaurantField.getText(), dishField.getText());
            wishList.addDemand(demand);
            System.out.println("Added demand: " + demand.getDish() + " at " + demand.getRestaurant());
            JOptionPane.showMessageDialog(mainFrame, 
                    "Demand added to your wishlist!",
                    "Added to Wishlist", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            // Clear the fields after adding
            dishField.setText("");
            restaurantField.setText("");
        });
        
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());
        backPanel.add(backButton);
        backPanel.add(addToWishListBtn);
        
        // Add all panels to main panel with proper spacing
        mainPanel.add(titlePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(dishPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(restaurantPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(backPanel);
        
        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    //MODIFIES: this
    //EFFECTS: consumes a cuisine and displays the restaurants associated with it.
    private void showCuisineRestaurants(Cuisine cuisine) {
        mainFrame.getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel(cuisine.getName() + " Restaurants");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        
        // Restaurant List Panel
        JPanel restaurantPanel = new JPanel();
        restaurantPanel.setLayout(new BoxLayout(restaurantPanel, BoxLayout.Y_AXIS));
        
        JScrollPane scrollPane = new JScrollPane(restaurantPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        for (Restaurant restaurant : cuisine.getRestaurants()) {
            JPanel restPanel = createRestaurantPanel(restaurant);
            
            // Make the entire panel clickable to view restaurant details
            restPanel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    showRestaurantDetails(restaurant, cuisine);
                }
                
                @Override
                public void mouseEntered(MouseEvent e) {
                    restPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    restPanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    restPanel.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                    restPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                }
            });
            
            restaurantPanel.add(restPanel);
            restaurantPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        // Back Button Panel
        JPanel backPanel = new JPanel();
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());
        backPanel.add(backButton);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(backPanel, BorderLayout.SOUTH);
        
        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }


    //MODIFIES: mainPanel
    //EFFECTS: creates a restaurant panel for the cuisine that the restaurant is associated with.
    private JPanel createRestaurantPanel(Restaurant restaurant) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        // Restaurant Image
        JLabel imageLabel = RestaurantImageUtil.createImageLabel(restaurant.getPicture());
        
        // Restaurant Info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 1));
        
        JLabel nameLabel = new JLabel("Name: " + restaurant.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");
        
        // Dishes
        JPanel dishesPanel = new JPanel();
        dishesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel dishesLabel = new JLabel("Dishes: ");
        dishesPanel.add(dishesLabel);
        
        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel(dish);
            dishLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            dishesPanel.add(dishLabel);
        }
        
        infoPanel.add(nameLabel);
        infoPanel.add(ratingLabel);
        infoPanel.add(dishesPanel);
        
        // Add to Wishlist Button
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add to Wishlist");
        
        // Check if the restaurant is already in the wishlist
        boolean inWishlist = wishList.contains(restaurant);
        
        if (inWishlist) {
            addButton.setText("Already in Wishlist");
            addButton.setEnabled(false);
        }
        
        addButton.addActionListener(e -> {
            wishList.addRestaurant(restaurant);
            JOptionPane.showMessageDialog(mainFrame, 
                    restaurant.getName() + " added to your wishlist!",
                    "Added to Wishlist", 
                    JOptionPane.INFORMATION_MESSAGE);
            addButton.setText("Already in Wishlist");
            addButton.setEnabled(false);
        });
        
        buttonPanel.add(addButton);
        
        panel.add(imageLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    //MODIFIES: this
    //EFFECTS: shows the fields of each specific restaurant in visual form
    private void showRestaurantDetails(Restaurant restaurant, Cuisine cuisine) {
        mainFrame.getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel(restaurant.getName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        
        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(20, 20));
        
        // Restaurant Large Image
        ImageIcon icon = RestaurantImageUtil.loadAndScaleImage(restaurant.getPicture(), 300, 240);
        JLabel imageLabel = new JLabel(icon != null ? icon : new ImageIcon());
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(0, 1, 5, 10));
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        
        JLabel cuisineLabel = new JLabel("Cuisine: " + restaurant.getCuisine());
        cuisineLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");
        ratingLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JLabel dishesHeaderLabel = new JLabel("Signature Dishes:");
        dishesHeaderLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        detailsPanel.add(cuisineLabel);
        detailsPanel.add(ratingLabel);
        detailsPanel.add(dishesHeaderLabel);
        
        // Display all dishes
        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel("• " + dish);
            dishLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            detailsPanel.add(dishLabel);
        }
        
        // Add to Wishlist Button
        JPanel wishlistPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton wishlistButton = new JButton("Add to Wishlist");
        
        // Check if the restaurant is already in the wishlist
        boolean inWishlist = wishList.contains(restaurant);
        
        if (inWishlist) {
            wishlistButton.setText("Already in Wishlist");
            wishlistButton.setEnabled(false);
        }
        
        wishlistButton.addActionListener(e -> {
            wishList.addRestaurant(restaurant);
            JOptionPane.showMessageDialog(mainFrame, 
                    restaurant.getName() + " added to your wishlist!",
                    "Added to Wishlist", 
                    JOptionPane.INFORMATION_MESSAGE);
            wishlistButton.setText("Already in Wishlist");
            wishlistButton.setEnabled(false);
        });
        
        wishlistPanel.add(wishlistButton);
        detailsPanel.add(wishlistPanel);
        
        contentPanel.add(imageLabel, BorderLayout.WEST);
        contentPanel.add(detailsPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back to " + cuisine.getName() + " Restaurants");
        backButton.addActionListener(e -> showCuisineRestaurants(cuisine));
        
        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.addActionListener(e -> displayMainMenu());
        
        buttonPanel.add(backButton);
        buttonPanel.add(mainMenuButton);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    //MODIFIES: this, wishlist
    //EFFECTS: shows the wishlist with all of its demands and restaurants
    private void showWishlist() {
        mainFrame.getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        
        // Remind user to save wishlist
        int result = JOptionPane.showConfirmDialog(
                mainFrame,
                "Would you like to save your wishlist?",
                "Save Wishlist",
                JOptionPane.YES_NO_OPTION);
                
        if (result == JOptionPane.YES_OPTION) {
            saveWishList();
        }
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("My Wishlist");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        
        // Content Panel - will hold both restaurants and demands
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        
        boolean hasRestaurants = !wishList.getRestaurants().isEmpty();
        boolean hasDemands = !wishList.getDemands().isEmpty();
        
        if (!hasRestaurants && !hasDemands) {
            // Both lists are empty
            JLabel emptyLabel = new JLabel("Your wishlist is empty. Add some restaurants or demands!");
            emptyLabel.setHorizontalAlignment(JLabel.CENTER);
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            contentPanel.add(emptyLabel, BorderLayout.CENTER);
        } else {
            // Create a panel that will contain both restaurants and demands
            JPanel combinedPanel = new JPanel();
            combinedPanel.setLayout(new BoxLayout(combinedPanel, BoxLayout.Y_AXIS));
            
            // Add restaurants section if there are any
            if (hasRestaurants) {
                JLabel restaurantsHeader = new JLabel("Restaurants");
                restaurantsHeader.setFont(new Font("Arial", Font.BOLD, 18));
                restaurantsHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
                combinedPanel.add(restaurantsHeader);
                combinedPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                
                for (Restaurant restaurant : wishList.getRestaurants()) {
                    JPanel restPanel = createWishlistRestaurantPanel(restaurant);
                    
                    // Make the entire panel clickable to view restaurant details
                    restPanel.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            // Determine which cuisine this restaurant belongs to
                            Cuisine cuisine = null;
                            if (restaurant.getCuisine().equals("Japanese")) {
                                cuisine = japaneseCuisine;
                            } else if (restaurant.getCuisine().equals("Fine Dining")) {
                                cuisine = fineDiningCuisine;
                            }
                            
                            if (cuisine != null) {
                                showRestaurantDetails(restaurant, cuisine);
                            }
                        }
                        
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            restPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
                            restPanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                        }
                        
                        @Override
                        public void mouseExited(MouseEvent e) {
                            restPanel.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                            restPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                        }
                    });
                    
                    combinedPanel.add(restPanel);
                    combinedPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                }
            }
            
            // Add demands section if there are any
            if (hasDemands) {
                JLabel demandsHeader = new JLabel("Custom Demands");
                demandsHeader.setFont(new Font("Arial", Font.BOLD, 18));
                demandsHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
                combinedPanel.add(demandsHeader);
                combinedPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                
                // Add a debug statement to verify demands are actually in the list
                System.out.println("Number of demands: " + wishList.getDemands().size());
                for (Demand demand : wishList.getDemands()) {
                    System.out.println("Adding demand to UI: " + demand.getDish() + " at " + demand.getRestaurant());
                    JPanel demandPanel = createWishListDemandPanel(demand);
                    demandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    combinedPanel.add(demandPanel);
                    combinedPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                }
            }
            
            JScrollPane scrollPane = new JScrollPane(combinedPanel);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            contentPanel.add(scrollPane, BorderLayout.CENTER);
        }
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());
        buttonPanel.add(backButton);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    //MODIFIES: this, wishlist
    //EFFECTS: creates an individual restaurant panel specifically for the wishlist.
    private JPanel createWishlistRestaurantPanel(Restaurant restaurant) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        // Restaurant Image
        JLabel imageLabel = RestaurantImageUtil.createImageLabel(restaurant.getPicture());
        
        // Restaurant Info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 1));
        
        JLabel nameLabel = new JLabel("Name: " + restaurant.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel cuisineLabel = new JLabel("Cuisine: " + restaurant.getCuisine());
        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");
        
        // Dishes
        JPanel dishesPanel = new JPanel();
        dishesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel dishesLabel = new JLabel("Dishes: ");
        dishesPanel.add(dishesLabel);
        
        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel(dish);
            dishLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            dishesPanel.add(dishLabel);
        }
        
        infoPanel.add(nameLabel);
        infoPanel.add(cuisineLabel);
        infoPanel.add(ratingLabel);
        infoPanel.add(dishesPanel);
        
        // Remove from Wishlist Button
        JPanel buttonPanel = new JPanel();
        JButton removeButton = new JButton("Remove from Wishlist");
        
        removeButton.addActionListener(e -> {
            wishList.removeRestaurant(restaurant);
            JOptionPane.showMessageDialog(mainFrame, 
                    restaurant.getName() + " removed from your wishlist!",
                    "Removed from Wishlist", 
                    JOptionPane.INFORMATION_MESSAGE);
            showWishlist(); // Refresh the wishlist view
        });
        
        buttonPanel.add(removeButton);
        
        panel.add(imageLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);
        
        return panel;
    }

    //MODIFIES: wishlist
    //EFFECTS: creates a demand panel specific for the wishlist
    private JPanel createWishListDemandPanel(Demand demand) {
        //Initialization
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        //Demand information
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout());

        JLabel dishLabel = new JLabel("Dish:" + demand.getDish());
        dishLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel restaurantLabel = new JLabel("Restaurant:" + demand.getRestaurant());
        restaurantLabel.setFont(new Font("Arial", Font.BOLD, 16));

        infoPanel.add(dishLabel);
        infoPanel.add(restaurantLabel);

        // Remove from Wishlist Button
        JPanel buttonPanel = new JPanel();
        JButton removeButton = new JButton("Remove from Wishlist");
        
        removeButton.addActionListener(e -> {
            wishList.removeDemand(demand);
            JOptionPane.showMessageDialog(mainFrame, 
                    " Demand removed from your wishlist!",
                    "Removed from Wishlist", 
                    JOptionPane.INFORMATION_MESSAGE);
            showWishlist(); // Refresh the wishlist view
        });

        buttonPanel.add(removeButton);
        
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);
        
        return panel;
    }   
    
    //MODIFIES: this
    //EFFECTS: uses json to save the wishlist, showing data persistence
    private void saveWishList() {
        try {
            jsonWriter.open();
            jsonWriter.write(wishList);
            jsonWriter.close();
            JOptionPane.showMessageDialog(mainFrame, 
                    "Saved wishlist to " + JSON_STORE,
                    "Save Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(mainFrame, 
                    "Unable to write to file: " + JSON_STORE,
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //EFFECTS: uses json to load the user's past wishlist
    private void loadWishList() {
        try {
            wishList = jsonReader.read();
            JOptionPane.showMessageDialog(mainFrame, 
                    "Loaded wishlist from " + JSON_STORE,
                    "Load Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(mainFrame, 
                    "Unable to read from file: " + JSON_STORE,
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //EFFECTS: runs the application
    public static void main(String[] args) {
       
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new RestaurantApp());
    }
} 