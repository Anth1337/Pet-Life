package org.group70;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class PetSelecter {

    private JButton dogButton, catButton, dragonButton;

    public PetSelecter() {
        initialize();
    }

    private void initialize() {
        // Create the frame
        JFrame frame = new JFrame("Pet Life - Select Your pet");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // Create a panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 40));

        // Load and scale icons (increased size)
        ImageIcon dogIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dog_normal.png").getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));
        ImageIcon catIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/cat_normal.png").getImage().getScaledInstance(75, 80, Image.SCALE_SMOOTH));
        ImageIcon dragonIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dragon_normal.png").getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));

        // Create buttons with scaled icons
        dogButton = new JButton("Dog", dogIcon);
        catButton = new JButton("Cat", catIcon);
        dragonButton = new JButton("Dragon", dragonIcon);

        dogButton.setPreferredSize(new Dimension(200, 200));
        catButton.setPreferredSize(new Dimension(200, 200));
        dragonButton.setPreferredSize(new Dimension(200, 200));

        dogButton.setFocusable(false);
        catButton.setFocusable(false);
        dragonButton.setFocusable(false);

        buttonPanel.add(dogButton);
        buttonPanel.add(catButton);
        buttonPanel.add(dragonButton);

        // Wrap the buttonPanel in a GridBagLayout to center it
        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.add(buttonPanel);

        // Add the wrapper panel to the frame
        frame.add(wrapperPanel, BorderLayout.CENTER);

        // Center the frame on the screen
        frame.setLocationRelativeTo(null);

        // Display the frame
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PetSelecter());
    }
}
