package org.group70;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ParentalControlsUI {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    public ParentalControlsUI() {
        frame = new JFrame("Parental Controls");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Add screens
        mainPanel.add(createPasswordScreen(), "PasswordScreen");
        mainPanel.add(createMainMenu(), "MainMenu");
        
        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private JPanel createPasswordScreen() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        JLabel label = new JLabel("Please enter the password to access the Parental Controls");
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginButton = new JButton("Enter");
        
        // Action for login button
        loginButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
        
        panel.add(label, gbc);
        gbc.gridy++;
        panel.add(passwordField, gbc);
        gbc.gridy++;
        panel.add(loginButton, gbc);
        
        return panel;
    }
    
    private JPanel createMainMenu() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        
        JButton limitationsButton = new JButton("Limitations");
        JButton statisticsButton = new JButton("Statistics");
        JButton revivePetButton = new JButton("Revive Pet");
        JButton exitButton = new JButton("Exit to Main Menu");
        
        // Exit button action
        exitButton.addActionListener(e -> cardLayout.show(mainPanel, "PasswordScreen"));
        
        panel.add(limitationsButton);
        panel.add(statisticsButton);
        panel.add(revivePetButton);
        panel.add(exitButton);
        
        return panel;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ParentalControlsUI::new);
    }
}