package UI_Swing;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class WishListWindow extends AbstractRestaurantsWindow{

    private JButton deleteFromWishlistBtn;
    
    public WishListWindow() {
        super("My Wishlist", vanBitesApp.getWishList().getRestaurants());
    }

     // MODIFIES: this
    // EFFECTS: creates and returns top bar panel
    @Override
    public JPanel createTopPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEADING));
        panel.add(createWishlistBtn());

        return panel;
    }

    // MODIFIES: AroundBC
    // EFFECTS: button listener: add
    private JButton createWishlistBtn() {

        deleteFromWishlistBtn = new JButton("Delete from my wishlist");
        deleteFromWishlistBtn.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteConformationPopUp();
            }
        });

        return deleteFromWishlistBtn;
    }

    private void deleteConformationPopUp() {
        String[] responses = {"Cancel", "Delete"};

        int confirmed = JOptionPane.showOptionDialog(getContentPane(),
                "Are you sure to delete the selected places from wishlist?",
                "Deleting from wishlist", JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, responses, responses[0]);

        if (confirmed == 1) {
            for (Restaurant r : renderer.getSelectedRestaurants()) {
                if (vanBitesApp.getWishList().contains(r)) {
                    vanBitesApp.getWishList().removeRestaurant(r);

                }
            }
            dispose();
            new WishListWindow();
        }
    }
}

