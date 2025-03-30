package ui;

import model.*;
import model.Event;
import model.EventLog;
import persistence.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class RestaurantApp extends JFrame {
    private static final String JSON_STORE = "./data/wishlist.json";

    private WishList wishList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JFrame mainFrame;

    // Cuisines
    private Cuisine japaneseCuisine;
    private Cuisine fineDiningCuisine;

    // EFFECTS: constructs the restaurant app
    public RestaurantApp() {
        initializeFields();
        initializeMainFrame();
        loadRestaurantData1();
        loadRestaurantData2();
        offerLoadWishlist();
        displayMainMenu();
    }

    // MODIFIES: this
    // EFFECTS: initializes cuisines as well as JSONObjects
    private void initializeFields() {
        wishList = new WishList();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        // Initialize cuisines
        japaneseCuisine = new Cuisine("Japanese");
        fineDiningCuisine = new Cuisine("Fine Dining");
    }

    // MODIFIES: this
    // EFFECTS: initializes the main frame of this app
    private void initializeMainFrame() {
        mainFrame = new JFrame("Welcome to VanBites!");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLocationRelativeTo(null);
    }

    // MODIFIES: this
    // EFFECTS: creates a pop-up that asks the user whether or not they want to load
    // their previous wishlist.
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

    // MODIFIES: this
    // EFFECTS: initializing all of the initial restaurant data.
    private void loadRestaurantData1() {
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

    }

    private void loadRestaurantData2() {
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
        Restaurant aloueBistro = new Restaurant("L'Alouette Bistro", "4.9", "aloueBistroImage.jpg", "Fine Dining");
        aloueBistro.addDish("Duck Confit");
        aloueBistro.addDish("Beef Tartare");
        fineDiningCuisine.addRestaurant(fiveSails);
        fineDiningCuisine.addRestaurant(blackAndBlue);
        fineDiningCuisine.addRestaurant(blueWaterCafe);
        fineDiningCuisine.addRestaurant(aloueBistro);

    }

    // MODIFIES: this
    // EFFECTS: displays the main menu UI
    private void displayMainMenu() {
        mainFrame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel titlePanel = createMainMenuTitlePanel();
        JPanel buttonPanel = createMainMenuButtonPanel();

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        mainFrame.setVisible(true);
    }

    // EFFECTS: creates the title panel for the main menu
    private JPanel createMainMenuTitlePanel() {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Vancouver Restaurant Guide");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    // EFFECTS: creates the button panel for the main menu with all action listeners
    private JPanel createMainMenuButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton[] buttons = createMainMenuButtons();
        addMainMenuButtonListeners(buttons);
        addButtonsToPanel(buttonPanel, buttons);

        return buttonPanel;
    }

    // EFFECTS: creates the buttons for the main menu
    private JButton[] createMainMenuButtons() {
        JButton japaneseButton = new JButton("Japanese Restaurants");
        JButton fineDiningButton = new JButton("Fine-Dining Restaurants");
        JButton wishlistButton = new JButton("My Wishlist");
        JButton demandButton = new JButton("Add an arbitrary demand");
        JButton quitButton = new JButton("Quit");

        // Style buttons
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        Dimension buttonSize = new Dimension(300, 60);

        JButton[] buttons = { japaneseButton, fineDiningButton, wishlistButton, demandButton, quitButton };

        for (JButton button : buttons) {
            button.setFont(buttonFont);
            button.setPreferredSize(buttonSize);
        }

        return buttons;
    }

    // EFFECTS: adds action listeners to the main menu buttons
    private void addMainMenuButtonListeners(JButton[] buttons) {
        JButton japaneseButton = buttons[0];
        JButton fineDiningButton = buttons[1];
        JButton wishlistButton = buttons[2];
        JButton demandButton = buttons[3];
        JButton quitButton = buttons[4];

        japaneseButton.addActionListener(e -> showCuisineRestaurants(japaneseCuisine));
        fineDiningButton.addActionListener(e -> showCuisineRestaurants(fineDiningCuisine));
        wishlistButton.addActionListener(e -> showWishlistWithFilter("all"));
        demandButton.addActionListener(e -> showDemandInterface());
        quitButton.addActionListener(e -> handleQuitButtonClick());
    }

    // EFFECTS: handles the quit button click event
    private void handleQuitButtonClick() {
        int result = JOptionPane.showConfirmDialog(
                mainFrame,
                "Would you like to save your wishlist before quitting?",
                "Save Wishlist",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            saveWishList();
            for (Event event : EventLog.getInstance()) {
                System.out.println(event.toString());
            }
            System.exit(0);
        } else if (result == JOptionPane.NO_OPTION) {
            for (Event event : EventLog.getInstance()) {
                System.out.println(event.toString());
            }
            System.exit(0);
        }
    }

    // EFFECTS: adds buttons to the provided panel
    private void addButtonsToPanel(JPanel panel, JButton[] buttons) {
        for (JButton button : buttons) {
            panel.add(button);
        }
    }

    // MODIFIES: this
    // EFFECTS: consumes a cuisine and displays the restaurants associated with it.
    private void showCuisineRestaurants(Cuisine cuisine) {
        mainFrame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel titlePanel = createCuisineTitlePanel(cuisine);
        JScrollPane scrollPane = createRestaurantListPanel(cuisine);
        JPanel buttonPanel = createCuisineButtonPanel(cuisine);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    // EFFECTS: creates the title panel for the cuisine restaurants view
    private JPanel createCuisineTitlePanel(Cuisine cuisine) {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel(cuisine.getName() + " Restaurants");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    // EFFECTS: creates the restaurant list panel with all restaurants for the
    // cuisine
    private JScrollPane createRestaurantListPanel(Cuisine cuisine) {
        JPanel restaurantPanel = new JPanel();
        restaurantPanel.setLayout(new BoxLayout(restaurantPanel, BoxLayout.Y_AXIS));

        for (Restaurant restaurant : cuisine.getRestaurants()) {
            JPanel restPanel = createRestaurantPanel(restaurant);
            addRestaurantPanelListeners(restPanel, restaurant, cuisine);
            restaurantPanel.add(restPanel);
            restaurantPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JScrollPane scrollPane = new JScrollPane(restaurantPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        return scrollPane;
    }

    // EFFECTS: adds mouse listeners to the restaurant panel for hover and click
    // effects
    private void addRestaurantPanelListeners(JPanel restPanel, Restaurant restaurant, Cuisine cuisine) {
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
    }

    // EFFECTS: creates the button panel for the cuisine restaurants view
    private JPanel createCuisineButtonPanel(Cuisine cuisine) {
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());
        buttonPanel.add(backButton);
        return buttonPanel;
    }

    // MODIFIES: mainPanel
    // EFFECTS: creates a restaurant panel for the cuisine that the restaurant is
    // associated with.
    private JPanel createRestaurantPanel(Restaurant restaurant) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        // Restaurant Image
        JLabel imageLabel = RestaurantImageUtil.createImageLabel(restaurant.getPicture());

        // Restaurant Components
        JPanel infoPanel = createRestaurantInfoPanel(restaurant);
        JPanel buttonPanel = createRestaurantButtonPanel(restaurant);

        panel.add(imageLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    // EFFECTS: creates panel for entering restaurant information
    private JPanel createRestaurantPanel(JTextField[] inputFields) {
        JPanel restaurantPanel = new JPanel();
        restaurantPanel.setLayout(new BoxLayout(restaurantPanel, BoxLayout.Y_AXIS));
        restaurantPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel restaurantLabel = new JLabel("What restaurant do you want it to be from?");
        restaurantLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        restaurantLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField restaurantField = new JTextField(20);
        restaurantField.setMaximumSize(new Dimension(Integer.MAX_VALUE, restaurantField.getPreferredSize().height));
        inputFields[1] = restaurantField; // Store reference to the field

        restaurantPanel.add(restaurantLabel);
        restaurantPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        restaurantPanel.add(restaurantField);

        return restaurantPanel;
    }

    // EFFECTS: creates the info panel with name, rating, and dishes for a
    // restaurant
    private JPanel createRestaurantInfoPanel(Restaurant restaurant) {
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 1));

        JLabel nameLabel = new JLabel("Name: " + restaurant.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");
        JPanel dishesPanel = createRestaurantDishesPanel(restaurant);

        infoPanel.add(nameLabel);
        infoPanel.add(ratingLabel);
        infoPanel.add(dishesPanel);

        return infoPanel;
    }

    // EFFECTS: creates a panel displaying the restaurant's dishes
    private JPanel createRestaurantDishesPanel(Restaurant restaurant) {
        JPanel dishesPanel = new JPanel();
        dishesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel dishesLabel = new JLabel("Dishes: ");
        dishesPanel.add(dishesLabel);

        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel(dish);
            dishLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            dishesPanel.add(dishLabel);
        }

        return dishesPanel;
    }

    // EFFECTS: creates a button panel with wishlist functionality for a restaurant
    private JPanel createRestaurantButtonPanel(Restaurant restaurant) {
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add to Wishlist");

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
        return buttonPanel;
    }

    // MODIFIES: this
    // EFFECTS: shows the fields of each specific restaurant in visual form
    private void showRestaurantDetails(Restaurant restaurant, Cuisine cuisine) {
        mainFrame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = createRestaurantDetailsTitlePanel(restaurant);
        JPanel contentPanel = createRestaurantDetailsContentPanel(restaurant);
        JPanel buttonPanel = createRestaurantDetailsButtonPanel(restaurant, cuisine);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    // EFFECTS: creates the title panel for restaurant details view
    private JPanel createRestaurantDetailsTitlePanel(Restaurant restaurant) {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel(restaurant.getName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    // EFFECTS: creates the content panel with image and details for the restaurant
    private JPanel createRestaurantDetailsContentPanel(Restaurant restaurant) {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(20, 20));

        JLabel imageLabel = createRestaurantDetailsImageLabel(restaurant);
        JPanel detailsPanel = createRestaurantDetailsInfoPanel(restaurant);

        contentPanel.add(imageLabel, BorderLayout.WEST);
        contentPanel.add(detailsPanel, BorderLayout.CENTER);

        return contentPanel;
    }

    // EFFECTS: creates the image label for the restaurant details view
    private JLabel createRestaurantDetailsImageLabel(Restaurant restaurant) {
        ImageIcon icon = RestaurantImageUtil.loadAndScaleImage(restaurant.getPicture(), 300, 240);
        JLabel imageLabel = new JLabel(icon != null ? icon : new ImageIcon());
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return imageLabel;
    }

    // EFFECTS: creates the details panel with restaurant information
    private JPanel createRestaurantDetailsInfoPanel(Restaurant restaurant) {
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(0, 1, 5, 10));
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        addBasicInfoToDetailsPanel(detailsPanel, restaurant);
        addDishesToDetailsPanel(detailsPanel, restaurant);
        addWishlistButtonToDetailsPanel(detailsPanel, restaurant);

        return detailsPanel;
    }

    // EFFECTS: adds basic restaurant info (cuisine, rating) to the details panel
    private void addBasicInfoToDetailsPanel(JPanel detailsPanel, Restaurant restaurant) {
        JLabel cuisineLabel = new JLabel("Cuisine: " + restaurant.getCuisine());
        cuisineLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");
        ratingLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel dishesHeaderLabel = new JLabel("Signature Dishes:");
        dishesHeaderLabel.setFont(new Font("Arial", Font.BOLD, 16));

        detailsPanel.add(cuisineLabel);
        detailsPanel.add(ratingLabel);
        detailsPanel.add(dishesHeaderLabel);
    }

    // EFFECTS: adds dishes to the details panel
    private void addDishesToDetailsPanel(JPanel detailsPanel, Restaurant restaurant) {
        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel("• " + dish);
            dishLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            detailsPanel.add(dishLabel);
        }
    }

    // EFFECTS: adds wishlist button to the details panel
    private void addWishlistButtonToDetailsPanel(JPanel detailsPanel, Restaurant restaurant) {
        JPanel wishlistPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton wishlistButton = new JButton("Add to Wishlist");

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
    }

    // EFFECTS: creates the button panel for restaurant details view
    private JPanel createRestaurantDetailsButtonPanel(Restaurant restaurant, Cuisine cuisine) {
        JPanel buttonPanel = new JPanel();

        JButton backButton = new JButton("Back to " + cuisine.getName() + " Restaurants");
        backButton.addActionListener(e -> showCuisineRestaurants(cuisine));

        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.addActionListener(e -> displayMainMenu());

        buttonPanel.add(backButton);
        buttonPanel.add(mainMenuButton);

        return buttonPanel;
    }

    // MODIFIES: this, wishlist
    // EFFECTS: shows the wishlist with filtering options (all, restaurants only, or
    // demands only)
    private void showWishlistWithFilter(String filter) {
        mainFrame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        offerSaveWishlist();

        JPanel northPanel = createWishlistHeaderPanel(filter);
        JPanel contentPanel = createWishlistContentPanel(filter);
        JPanel buttonPanel = createWishlistButtonPanel();

        mainPanel.add(northPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    // EFFECTS: offers to save the wishlist
    private void offerSaveWishlist() {
        int result = JOptionPane.showConfirmDialog(
                mainFrame,
                "Would you like to save your wishlist?",
                "Save Wishlist",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            saveWishList();
        }
    }

    // EFFECTS: creates the header panel for the wishlist view with title and
    // filters
    private JPanel createWishlistHeaderPanel(String filter) {
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS));

        JPanel titlePanel = createWishlistTitlePanel();
        JPanel filterPanel = createWishlistFilterPanel(filter);

        titlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        filterPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        northPanel.add(titlePanel);
        northPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        northPanel.add(filterPanel);

        return northPanel;
    }

    // EFFECTS: creates the title panel for the wishlist view
    private JPanel createWishlistTitlePanel() {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("My Wishlist");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    // EFFECTS: creates the filter buttons panel for the wishlist view
    private JPanel createWishlistFilterPanel(String filter) {
        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(new FlowLayout());

        JButton showAllButton = new JButton("Show All");
        JButton showRestaurantsButton = new JButton("Show Restaurants Only");
        JButton showDemandsButton = new JButton("Show Demands Only");

        configureFilterButtons(filter, showAllButton, showRestaurantsButton, showDemandsButton);

        filterPanel.add(showAllButton);
        filterPanel.add(showRestaurantsButton);
        filterPanel.add(showDemandsButton);

        return filterPanel;
    }

    // EFFECTS: configures the filter buttons with state, style, and listeners
    private void configureFilterButtons(String filter, JButton showAllButton,
            JButton showRestaurantsButton, JButton showDemandsButton) {
        // Set button states
        showAllButton.setEnabled(!filter.equals("all"));
        showRestaurantsButton.setEnabled(!filter.equals("restaurants"));
        showDemandsButton.setEnabled(!filter.equals("demands"));

        // Visual indicator for active filter
        setActiveFilterButtonStyle(filter, showAllButton, showRestaurantsButton, showDemandsButton);

        // Add tooltips
        addFilterButtonTooltips(showAllButton, showRestaurantsButton, showDemandsButton);

        // Add action listeners
        showAllButton.addActionListener(e -> showWishlistWithFilter("all"));
        showRestaurantsButton.addActionListener(e -> showWishlistWithFilter("restaurants"));
        showDemandsButton.addActionListener(e -> showWishlistWithFilter("demands"));
    }

    // EFFECTS: sets the active filter button style
    private void setActiveFilterButtonStyle(String filter, JButton showAllButton,
            JButton showRestaurantsButton, JButton showDemandsButton) {
        if (filter.equals("all")) {
            showAllButton.setBackground(new Color(220, 240, 255));
            showAllButton.setFont(new Font("Arial", Font.BOLD, 12));
        } else if (filter.equals("restaurants")) {
            showRestaurantsButton.setBackground(new Color(220, 240, 255));
            showRestaurantsButton.setFont(new Font("Arial", Font.BOLD, 12));
        } else if (filter.equals("demands")) {
            showDemandsButton.setBackground(new Color(220, 240, 255));
            showDemandsButton.setFont(new Font("Arial", Font.BOLD, 12));
        }
    }

    // EFFECTS: adds tooltips to the filter buttons
    private void addFilterButtonTooltips(JButton showAllButton, JButton showRestaurantsButton,
            JButton showDemandsButton) {
        showAllButton.setToolTipText("Show both restaurants and custom demands");
        showRestaurantsButton.setToolTipText("Show only restaurants in your wishlist");
        showDemandsButton.setToolTipText("Show only custom demands in your wishlist");
    }

    // EFFECTS: creates the content panel for the wishlist with filtered items
    private JPanel createWishlistContentPanel(String filter) {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        boolean hasRestaurants = !wishList.getRestaurants().isEmpty();
        boolean hasDemands = !wishList.getDemands().isEmpty();

        boolean showRestaurants = filter.equals("all") || filter.equals("restaurants");
        boolean showDemands = filter.equals("all") || filter.equals("demands");

        boolean noItemsToShow = (!hasRestaurants || !showRestaurants) && (!hasDemands || !showDemands);

        if (noItemsToShow) {
            showEmptyWishlistMessage(contentPanel, hasRestaurants, hasDemands);
        } else {
            showFilteredWishlistItems(contentPanel, hasRestaurants, hasDemands, showRestaurants, showDemands);
        }

        return contentPanel;
    }

    // EFFECTS: shows a message when there are no items to display in the wishlist
    private void showEmptyWishlistMessage(JPanel contentPanel, boolean hasRestaurants, boolean hasDemands) {
        JLabel emptyLabel = new JLabel("No items to display with current filter.");
        if (!hasRestaurants && !hasDemands) {
            emptyLabel.setText("Your wishlist is empty. Add some restaurants or demands!");
        }
        emptyLabel.setHorizontalAlignment(JLabel.CENTER);
        emptyLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        contentPanel.add(emptyLabel, BorderLayout.CENTER);
    }

    // EFFECTS: shows filtered wishlist items based on the filter
    private void showFilteredWishlistItems(JPanel contentPanel, boolean hasRestaurants,
            boolean hasDemands, boolean showRestaurants, boolean showDemands) {
        JPanel combinedPanel = new JPanel();
        combinedPanel.setLayout(new BoxLayout(combinedPanel, BoxLayout.Y_AXIS));

        if (hasRestaurants && showRestaurants) {
            addRestaurantsToWishlistPanel(combinedPanel);
        }

        if (hasDemands && showDemands) {
            addDemandsToWishlistPanel(combinedPanel);
        }

        JScrollPane scrollPane = new JScrollPane(combinedPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
    }

    // EFFECTS: adds restaurants to the wishlist panel
    private void addRestaurantsToWishlistPanel(JPanel panel) {
        JLabel restaurantsHeader = new JLabel("Restaurants");
        restaurantsHeader.setFont(new Font("Arial", Font.BOLD, 18));
        restaurantsHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(restaurantsHeader);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        for (Restaurant restaurant : wishList.getRestaurants()) {
            JPanel restPanel = createWishlistRestaurantPanel(restaurant);
            addWishlistRestaurantListeners(restPanel, restaurant);
            panel.add(restPanel);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
    }

    // EFFECTS: adds mouse listeners to the wishlist restaurant panel
    private void addWishlistRestaurantListeners(JPanel restPanel, Restaurant restaurant) {
        restPanel.addMouseListener(new MouseAdapter() {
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
    }

    // EFFECTS: adds demands to the wishlist panel
    private void addDemandsToWishlistPanel(JPanel panel) {
        JLabel demandsHeader = new JLabel("Custom Demands");
        demandsHeader.setFont(new Font("Arial", Font.BOLD, 18));
        demandsHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(demandsHeader);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        System.out.println("Number of demands: " + wishList.getDemands().size());
        for (Demand demand : wishList.getDemands()) {
            System.out.println("Adding demand to UI: " + demand.getDish() + " at " + demand.getRestaurant());
            JPanel demandPanel = createWishListDemandPanel(demand);
            demandPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(demandPanel);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
    }

    // EFFECTS: creates button panel for the wishlist view
    private JPanel createWishlistButtonPanel() {
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());
        buttonPanel.add(backButton);
        return buttonPanel;
    }

    // MODIFIES: this
    // EFFECTS: uses json to save the wishlist, showing data persistence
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

    // EFFECTS: uses json to load the user's past wishlist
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

    //EFFECTS: Show the user interface for generating an arbitrary cuisine
    private void showDemandInterface() {
        mainFrame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = createDemandTitlePanel();
        JTextField[] inputFields = new JTextField[2];
        JPanel dishPanel = createDishPanel(inputFields);
        JPanel restaurantPanel = createRestaurantPanel(inputFields);
        JPanel buttonPanel = createDemandButtonPanel(inputFields);

        addPanelsToDemandInterface(mainPanel, titlePanel, dishPanel, restaurantPanel, buttonPanel);

        mainFrame.add(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    // EFFECTS: creates the title panel for the demand interface
    private JPanel createDemandTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel titleLabel = new JLabel("Add an arbitrary demand!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    // EFFECTS: creates panel for entering dish information
    private JPanel createDishPanel(JTextField[] inputFields) {
        JPanel dishPanel = new JPanel();
        dishPanel.setLayout(new BoxLayout(dishPanel, BoxLayout.Y_AXIS));
        dishPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel dishLabel = new JLabel("Enter what dish you want!");
        dishLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        dishLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField dishField = new JTextField(20);
        dishField.setMaximumSize(new Dimension(Integer.MAX_VALUE, dishField.getPreferredSize().height));
        inputFields[0] = dishField; // Store reference to the field

        dishPanel.add(dishLabel);
        dishPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        dishPanel.add(dishField);

        return dishPanel;
    }

    // EFFECTS: creates button panel for the demand interface
    private JPanel createDemandButtonPanel(JTextField[] inputFields) {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField dishField = inputFields[0];
        JTextField restaurantField = inputFields[1];

        JButton addToWishListBtn = new JButton("Add to Wishlist");
        addToWishListBtn.addActionListener(e -> handleAddDemandClick(dishField, restaurantField));

        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> displayMainMenu());

        buttonPanel.add(backButton);
        buttonPanel.add(addToWishListBtn);

        return buttonPanel;
    }

    // EFFECTS: handles the add demand button click
    private void handleAddDemandClick(JTextField dishField, JTextField restaurantField) {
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
    }

    // EFFECTS: adds all panels to the main panel with proper spacing
    private void addPanelsToDemandInterface(JPanel mainPanel, JPanel titlePanel,
            JPanel dishPanel, JPanel restaurantPanel, JPanel buttonPanel) {
        mainPanel.add(titlePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(dishPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(restaurantPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(buttonPanel);
    }

    // EFFECTS: creates a restaurant panel for the wishlist
    private JPanel createWishlistRestaurantPanel(Restaurant restaurant) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        // Restaurant Image
        JLabel imageLabel = RestaurantImageUtil.createImageLabel(restaurant.getPicture());

        // Restaurant Info
        JPanel infoPanel = createWishlistRestaurantInfoPanel(restaurant);

        // Remove from Wishlist Button
        JPanel buttonPanel = createWishlistRemoveButtonPanel(restaurant);

        panel.add(imageLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    // EFFECTS: creates the info panel for a wishlist restaurant item
    private JPanel createWishlistRestaurantInfoPanel(Restaurant restaurant) {
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 1));

        JLabel nameLabel = new JLabel("Name: " + restaurant.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel cuisineLabel = new JLabel("Cuisine: " + restaurant.getCuisine());
        JLabel ratingLabel = new JLabel("Rating: " + restaurant.getRating() + " ★");

        JPanel dishesPanel = createWishlistRestaurantDishesPanel(restaurant);

        infoPanel.add(nameLabel);
        infoPanel.add(cuisineLabel);
        infoPanel.add(ratingLabel);
        infoPanel.add(dishesPanel);

        return infoPanel;
    }

    // EFFECTS: creates the dishes panel for a wishlist restaurant item
    private JPanel createWishlistRestaurantDishesPanel(Restaurant restaurant) {
        JPanel dishesPanel = new JPanel();
        dishesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel dishesLabel = new JLabel("Dishes: ");
        dishesPanel.add(dishesLabel);

        for (String dish : restaurant.getDishes()) {
            JLabel dishLabel = new JLabel(dish);
            dishLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            dishesPanel.add(dishLabel);
        }

        return dishesPanel;
    }

    // EFFECTS: creates the remove button panel for a wishlist restaurant item
    private JPanel createWishlistRemoveButtonPanel(Restaurant restaurant) {
        JPanel buttonPanel = new JPanel();
        JButton removeButton = new JButton("Remove from Wishlist");

        removeButton.addActionListener(e -> {
            wishList.removeRestaurant(restaurant);
            JOptionPane.showMessageDialog(mainFrame,
                    restaurant.getName() + " removed from your wishlist!",
                    "Removed from Wishlist",
                    JOptionPane.INFORMATION_MESSAGE);
            showWishlistWithFilter("all"); // Refresh the wishlist view
        });

        buttonPanel.add(removeButton);
        return buttonPanel;
    }

    // MODIFIES: wishlist
    // EFFECTS: creates a demand panel specific for the wishlist
    private JPanel createWishListDemandPanel(Demand demand) {
        // Initialization
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setPreferredSize(new Dimension(700, 150));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        // Demand information
        JPanel infoPanel = createDemandInfoPanel(demand);

        // Remove from Wishlist Button
        JPanel buttonPanel = createDemandRemoveButtonPanel(demand);

        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    // EFFECTS: creates the info panel for a wishlist demand item
    private JPanel createDemandInfoPanel(Demand demand) {
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout());

        JLabel dishLabel = new JLabel("Dish: " + demand.getDish());
        dishLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel restaurantLabel = new JLabel("Restaurant: " + demand.getRestaurant());
        restaurantLabel.setFont(new Font("Arial", Font.BOLD, 16));

        infoPanel.add(dishLabel);
        infoPanel.add(restaurantLabel);

        return infoPanel;
    }

    // EFFECTS: creates the remove button panel for a wishlist demand item
    private JPanel createDemandRemoveButtonPanel(Demand demand) {
        JPanel buttonPanel = new JPanel();
        JButton removeButton = new JButton("Remove from Wishlist");

        removeButton.addActionListener(e -> {
            wishList.removeDemand(demand);
            JOptionPane.showMessageDialog(mainFrame,
                    "Demand removed from your wishlist!",
                    "Removed from Wishlist",
                    JOptionPane.INFORMATION_MESSAGE);
            showWishlistWithFilter("all"); // Refresh the wishlist view
        });

        buttonPanel.add(removeButton);
        return buttonPanel;
    }

    // EFFECTS: runs the application
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new RestaurantApp());
    }
}