package UI_Swing;

import model.*;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AddRestaurantWindow extends JFrame{

    Dimension frameDimensions;
    JPanel mainPanel;
    String cuisine;
    String picturePath;
    PropertyPanelClass name;
    PropertyPanelClass rating;
    PropertyPanelClass dishes;
    JFileChooser imageFileChooser;
    int imageApproved = -2;
    Restaurant restaurant;

    public AddRestaurantWindow(String cuisine) {

        picturePath = "null.png";
        this.cuisine = cuisine;
        frameDimensions = new Dimension(750, 550);

    }

    //MODIFIES: this
    //EFFECTS: setup the frame of the window
    private void frameSetup() {
        setTitle("Add a place");
        setSize(frameDimensions.width, frameDimensions.height);
        setResizable(false);
        setIconImage(new ImageIcon("src/res/app_logo.png").getImage());
        setLocationRelativeTo(null);
        setOnClosePopUpMsg();
    }

    //EFFECTS: listener to refresh the parent window when close this window
    private void setOnClosePopUpMsg() {
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                refreshTheList();
            }
        });
    }

    //EFFECTS: show up an updated window of japanese restaurant or fine-dining restaurant
    private void refreshTheList() {
        if (cuisine.equals("Japanese")) {
            new JapaneseRestaurantsWindow();
        } else if (cuisine.equals("FineDining")) {
            new FineDiningRestaurantsWindow();
        } 
    }

    //MODIFIES: this
    //EFFECTS: creates the main panel where adding the entry fields
    private JPanel createMainPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 0, 0));

        name = new PropertyPanelClass("Name");
        JPanel namePanel = name.getPropertyPanel();

        rating = new PropertyPanelClass("Rating");
        JPanel ratingPanel = rating.getPropertyPanel();

        dishes = new PropertyPanelClass("Dishes");
        JPanel dishesPanel = rating.getPropertyPanel();

        panel.add(namePanel);
        panel.add(ratingPanel);
        panel.add(dishesPanel);
        panel.add(createPicturePanel());

        panel.add(createBottomBar());

        return panel;

    
    }

    //MODIFIES: this
    //EFFECTS: creates the panel of picture field
    private JPanel createPicturePanel() {

        JPanel picturePanel = new JPanel(new BorderLayout());

        picturePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12),
            BorderFactory.createLineBorder(new Color(204, 204, 204))));

            JLabel pictureLabel = new JLabel("Image");
            pictureLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));
    
            pictureLabel.setPreferredSize(new Dimension(75, 25));
    
    
            JButton chooseImageBtn = new JButton("Choose an image...");
            chooseImageBtn.addActionListener(new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    imageFileChooser = new JFileChooser();
                    imageFileChooser.setFileFilter(
                            new FileNameExtensionFilter("jpg, jpeg, png, images", "jpg", "jpeg", "png"));
    
                    imageApproved = imageFileChooser.showOpenDialog(null);
    
                }
            });
    
            picturePanel.add(pictureLabel, BorderLayout.WEST);
            picturePanel.add(chooseImageBtn, BorderLayout.CENTER);
    
            return picturePanel;
    }


    //MODIFIES: this
    //EFFECTS: creates the bottom panel and its buttons
    private JPanel createBottomBar() {
        JPanel panel = new JPanel(new FlowLayout());

        panel.add(createAddButton());
        panel.add(createClearButton());


        return panel;
    }

    //MODIFIES: this
    //EFFECTS: creates the clear button and sets up its listener to clear 
    // all fields when button is clikced
    private JButton createClearButton() {
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener (new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                name.getPropertyTextField().setText("");
                rating.getPropertyTextField().setText("");
                dishes.getPropertyTextField().setText("");

                imageFileChooser = new JFileChooser();
                picturePath = "null.png";
            }
        });
        return clearBtn;
    }

    //MODIFIES: this
    //EFFECTS: creates the add buttion and sets up its listener to add 
    // the place to the appropriate list
    private JButton createAddButton() {

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {

                dealWithFileChooser();


                //HAVE TO CHANGE THE MODEL CLASS OF RESTAURANT
                //GET A STRING CUISINE.
                restaurant = new Restaurant(name.getPropertyTextField().getText(), rating.getPropertyTextField().getText(), 
                picturePath, cuisine);

                addRestaurantToAppropriate();
                dispose();
                refreshTheList();

            }


            });

            return addBtn;
    }

    //EFFECTS: add the restaurant to the appropriate list of japanese or fine-dining
    private void addRestaurantToAppropriate()  {
        if (cuisine.equals(VanBitesApp.JAPANESE_CATEGORY)) {

            SuggestedRestaurantsWorkroom col = AbstractRestaurantsWindow.vanBitesApp.getJapaneseRoom();

            if (!col.contains(restaurant)) {
                col.getRestaurantsSet().add(restaurant);
                JOptionPane.showMessageDialog(getContentPane(), "Added Successfully!");

            } else {
                JOptionPane.showMessageDialog(getContentPane(), "Restaurant already exists!");
            }
        } else if (cuisine.equals(VanBitesApp.FINEDINING_CATEGORY)) {

            SuggestedRestaurantsWorkroom col = AbstractRestaurantsWindow.vanBitesApp.getFineDiningRoom();
            if (!col.contains(restaurant)) {
                col.getRestaurantsSet().add(restaurant);
                JOptionPane.showMessageDialog(getContentPane(), "Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(getContentPane(), "Place already exists!");
            }

        }
            
        }
    

    //EFFECTS: copy the selected picture to the program's directory res
    // and sets its name based onthe text in the name field
    private void dealWithFileChooser() {
        if (imageApproved == JFileChooser.APPROVE_OPTION) {


            try {
                String newPictureName = name.getPropertyTextField().getText().replace(" ", "_").toLowerCase();
                String newPictureExtension = imageFileChooser.getSelectedFile().getName().substring(
                    imageFileChooser.getSelectedFile().getName().indexOf("."));
                    Files.copy(Paths.get(imageFileChooser.getSelectedFile().getPath()),
                            Paths.get("/Users/Tim/Downloads/CPSC210//"
                                    + "project-l5e0g/src/res/places pictures/"
                                    + newPictureName
                                    + newPictureExtension));
                     picturePath = newPictureName + newPictureExtension;
                                    
            } catch (IOException e) {
                System.out.println("already exists picture");
            } catch (NullPointerException ignored) {
                System.out.println("ERROR UP HERE");
            }
        }
    }
    

    






    //Represents class of to each property panel field
    private class PropertyPanelClass {
        private JPanel propertyPanel;
        private JTextField propertyTextField;

        //EFFECTS: creates a panel for the specific property
        private PropertyPanelClass(String propertyName) {

            propertyPanel = new JPanel(new BorderLayout());

            propertyPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12),
                BorderFactory.createLineBorder(new Color(204, 204, 204))));
                   

            JLabel propertyLabel = new JLabel(propertyName);
            
            propertyLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

            propertyLabel.setPreferredSize(new Dimension(75, 25));


            propertyTextField = new JTextField();

            propertyTextField.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 10));

            propertyPanel.add(propertyLabel, BorderLayout.WEST);
            propertyPanel.add(propertyTextField, BorderLayout.CENTER);
        }


        private JPanel getPropertyPanel() {
            return propertyPanel;
        }

        private JTextField getPropertyTextField() {
            return propertyTextField;
        }
    }
}


