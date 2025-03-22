package UI_Swing;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.util.Collection;

import model.*;

public abstract class AbstractRestaurantsWindow extends JFrame{

    public static VanBitesApp vanBitesApp = new VanBitesApp();
    protected RestaurantsJListRenderer renderer;
    private JPanel mainPanel;
    private Collection<Restaurant> restaurantsCollection;
    private Dimension frameSize;

    //EFFECTS: constructs a new window
    public AbstractRestaurantsWindow(String frameTitle, Collection<Restaurant> list) {

        frameSize = new Dimension(750, 550);

        restaurantsCollection = list;

        renderer = new RestaurantsJListRenderer();

        frameSetup(frameTitle);

        mainPanel = createMainPanel();
        mainPanel.add(createTopPanel(), BorderLayout.NORTH);
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);

        
    }

    //EFFECTS: creates the top panel
    public JPanel createTopPanel() {
        return null;
    }

    
    //MODIFIES: this
    //EFFECTS: sets up the window frame
    private void frameSetup(String frameTitle) {
        setTitle(frameTitle);
        setSize(frameSize);
        setResizable(false);
        setIconImage(new ImageIcon("src/res/app_logo.png").getImage());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    // EFFECTS: creates and returns the wrapper container
    private JPanel createMainPanel() {
        return new JPanel(new BorderLayout());
    }

     // EFFECTS: creates and returns the panel at the center of the page
     private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(createRestaurantsJList(restaurantsCollection)),
                BorderLayout.CENTER);

        return panel;
    }

     // EFFECTS: creates and returns a JList of restaurants using the custom renderer
     private JList<Restaurant> createRestaurantsJList(Collection<Restaurant> list) {

        DefaultListModel<Restaurant> model = new DefaultListModel<>();

        for (Restaurant r : list) {
            model.addElement(r);
        }

        JList<Restaurant> restaurantsJList = new JList<>(model);

        restaurantsJList.setCellRenderer((ListCellRenderer<? super Restaurant>) renderer);

        return restaurantsJList;

    }

}
