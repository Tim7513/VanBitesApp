package UI_Swing;

import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Collection;


public class SuggestedRestaurantsWindow extends AbstractRestaurantsWindow{


    private JButton addToWishlistBtn;
    private JButton addNewRestaurantBtn;
    private String cuisine;

    //EFFECTS: constructs a new window
    public SuggestedRestaurantsWindow(String frameTitle, Collection<Restaurant> list) {
        super(frameTitle, list);

        addToWishListBtnListener();
        addNewRestaurantBtnListener();

        cuisine = checkCuisine();
    }

    //EFFECTS: checks whether the list is for individual or family trip
    private String checkCuisine() {

        if (getTitle().equals("Japanese Suggested palces")) {
            cuisine = "japanese";
        } else {
            cuisine = "family";
        }

        return cuisine;

    }

    //MODIFIES: this
    //EFFECTS: creates and returns otp bar panel
    @Override
    public JPanel createTopPanel() {
        JPanel panel= new JPanel(new FlowLayout(FlowLayout.LEADING));
        addToWishlistBtn = new JButton("Add to my wishlist");

        addNewRestaurantBtn = new JButton("Suggest a restaurant");
        panel.add(addNewRestaurantBtn);

        return panel;

    }

    //MODIFIES: VanBitesApp
    //EFFECTS: button listener: add
    private void addToWishListBtnListener() {
        addToWishlistBtn.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {

                for (Restaurant r : renderer.getSelectedRestaurants()) {
                    if (!vanBitesApp.getWishList().contains(r)) {
                        vanBitesApp.getWishList().add(r);
                    }
                }

            }

        });
    }

    //MODIFIES: this
    //EFFECTS: disposes this window when the add button is clicked (no need to duplicate windows)
    private void addNewRestaurantBtnListener() {
        addNewRestaurantBtn.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddRestaurantWindow(cuisine);
                dispose();
            }
        }
        );

    

    }
}


