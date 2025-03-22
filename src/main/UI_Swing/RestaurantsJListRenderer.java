package UI_Swing;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import model.*;

public class RestaurantsJListRenderer implements ListCellRenderer<Restaurant> {

    private JPanel mainPanel;
    private JPanel textPanel;
    private JLabel restaurantName; 
    private JLabel restaurantRating;
    private JLabel restaurantDishes;
    private JLabel restaurantImage;
    private Dimension imageDimensions;
    private ArrayList<Restaurant> selectedRestaurants;
    private Restaurant value;
    private JList<? extends Restaurant> list;


    //EFFECTS: construct the rendere
    public RestaurantsJListRenderer() {

        mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        restaurantName = new JLabel();
        restaurantRating = new JLabel();
        restaurantDishes = new JLabel();
        restaurantImage = new JLabel();

        textPanel = new JPanel(new GridLayout(0, 1));
        textPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 10));
        textPanel.add(restaurantName);
        textPanel.add(restaurantRating);
        textPanel.add(restaurantDishes);
        
        mainPanel.add(textPanel, BorderLayout.CENTER);
        mainPanel.add(restaurantImage, BorderLayout.WEST);

        selectedRestaurants = new ArrayList<>();



        

    }


    @Override
    public Component getListCellRendererComponent(JList<? extends Restaurant> list, Restaurant value, int index,
                                                  boolean isSelected, boolean cellHasFocus) {

        imageDimensions = new Dimension(150, 125);
        this.value = value;
        this.list = list;
        dataSetup();

        restaurantName.setOpaque(true);
        restaurantRating.setOpaque(true);
        restaurantDishes.setOpaque(true);
        restaurantImage.setOpaque(true);

        if (isSelected) {
            itemSelected();

        } else {
            itemReleased();
        }

        return mainPanel;
    }

    //MODIFIES: this
    //EFFECTS: the actions happen when items are no longer selected
    private void itemReleased() {
        textPanel.setBorder(BorderFactory.createLineBorder(list.getBackground(), 10));
        restaurantName.setBackground(list.getBackground());
        restaurantRating.setBackground(list.getBackground());
        restaurantDishes.setBackground(list.getBackground());
        restaurantImage.setBackground(list.getBackground());
        if (selectedRestaurants.contains(value)) {
            selectedRestaurants.remove(value);
        }
    }

    //MODIFIES: this
    //EFFECTS: the actions happen when items are being selected
    private void itemSelected() {
        textPanel.setBorder(BorderFactory.createLineBorder(list.getSelectionBackground(), 10));
        mainPanel.setBackground(list.getSelectionBackground());
        restaurantName.setBackground(list.getSelectionBackground());
        restaurantRating.setBackground(list.getSelectionBackground());
        restaurantDishes.setBackground(list.getSelectionBackground());
        restaurantImage.setBackground(list.getSelectionBackground());

        if (!selectedRestaurants.contains(value)) {
            selectedRestaurants.add(value);
        }
    }

     // MODIFIES: this
    // EFFECTS: assigns the data to its appropriate field in the list
    private void dataSetup() {
        restaurantName.setText(value.getName());
        restaurantRating.setText(value.getRating());
        restaurantDishes.setText(value.getRating());
        restaurantImage.setPreferredSize(imageDimensions);
        restaurantImage.setBorder(BorderFactory.createLineBorder(Color.red, 2));
        String iconPath;

        if (value.getPicture() != null) {
            iconPath = "src/res/places pictures/" + value.getPicture();
        } else {
            iconPath = "src/res/places pictures/null.png";
        }

        ImageIcon imageIcon = new ImageIcon(
                new ImageIcon(iconPath).getImage().getScaledInstance(
                        imageDimensions.width, imageDimensions.height, Image.SCALE_DEFAULT));
        restaurantImage.setIcon(imageIcon);
    }

    public ArrayList<Restaurant> getSelectedRestaurants() {
        return selectedRestaurants;
    }



}
