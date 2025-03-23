package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class RestaurantImageUtil {
    private static final String RESOURCE_PATH = "src/main/res/";
    
   
    //EFFECTS: retrieves from folder and scales it
    public static ImageIcon loadAndScaleImage(String imageName, int width, int height) {
        try {
            File imageFile = new File(RESOURCE_PATH + imageName);
            if (!imageFile.exists()) {
                System.out.println("Image not found: " + imageName);
                return null;
            }
            
            BufferedImage img = ImageIO.read(imageFile);
            Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        } catch (IOException e) {
            System.out.println("Error loading image: " + imageName);
            e.printStackTrace();
            return null;
        }
    }
    
   //EFFECTS: takes the image, and creates a label for it, setting border and making it fine for a panel.
    public static JLabel createImageLabel(String imageName) {
        ImageIcon icon = loadAndScaleImage(imageName, 150, 120);
        
        if (icon != null) {
            JLabel imageLabel = new JLabel(icon);
            imageLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            return imageLabel;
        } else {
            // Create placeholder if image can't be loaded
            JLabel placeholder = new JLabel("No Image");
            placeholder.setPreferredSize(new Dimension(150, 120));
            placeholder.setHorizontalAlignment(JLabel.CENTER);
            placeholder.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            return placeholder;
        }
    }
} 