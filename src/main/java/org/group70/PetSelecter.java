package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class PetSelecter extends JDialog {

    private JButton dogButton, catButton, dragonButton;
    private PetType petType = null;

    public PetSelecter(JFrame parent) {
        super(parent, "Pet Life - Select Your Pet", true); // true = modal
        initialize();
    }

    private void initialize() {
        setSize(800, 600);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 40));

        ImageIcon dogIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dog_normal.png")
                .getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));
        ImageIcon catIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/cat_normal.png")
                .getImage().getScaledInstance(75, 80, Image.SCALE_SMOOTH));
        ImageIcon dragonIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dragon_normal.png")
                .getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));

        dogButton = new JButton("Dog", dogIcon);
        catButton = new JButton("Cat", catIcon);
        dragonButton = new JButton("Dragon", dragonIcon);

        dogButton.setPreferredSize(new Dimension(200, 200));
        catButton.setPreferredSize(new Dimension(200, 200));
        dragonButton.setPreferredSize(new Dimension(200, 200));

        dogButton.setFocusable(false);
        catButton.setFocusable(false);
        dragonButton.setFocusable(false);

        dogButton.addActionListener(e -> {
            petType = PetType.DOG;
            dispose();
        });

        catButton.addActionListener(e -> {
            petType = PetType.CAT;
            dispose();
        });

        dragonButton.addActionListener(e -> {
            petType = PetType.DRAGON;
            dispose();
        });

        buttonPanel.add(dogButton);
        buttonPanel.add(catButton);
        buttonPanel.add(dragonButton);

        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.add(buttonPanel);

        add(wrapperPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    public PetType getPetType() {
        return petType;
    }
}
