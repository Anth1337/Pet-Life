package org.group70;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

public class ParentalControlsUI {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Start start;


    public ParentalControlsUI() {
        frame = new JFrame("Parental Controls");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add screens
        mainPanel.add(createPasswordScreen(), "PasswordScreen");
        mainPanel.add(createMainMenu(), "MainMenu");
        mainPanel.add(createLimitationsPanel(), "Limitations");
        mainPanel.add(createStatisticsPanel(), "Statistics");
        mainPanel.add(createRevivePetPanel(), "RevivePet");

        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createPasswordScreen() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel label = new JLabel("Please enter the password to access the Parental Controls");
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginButton = new JButton("Enter");

        loginButton.addActionListener(e -> {
            // if (parentalControls.checkPassword(new String(passwordField.getPassword()))) {
            cardLayout.show(mainPanel, "MainMenu");
            // } else {
            //     JOptionPane.showMessageDialog(frame, "Incorrect Password", "Error", JOptionPane.ERROR_MESSAGE);
            // }
        });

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
        JButton backToMenu = new JButton("Back");

        limitationsButton.addActionListener(e -> cardLayout.show(mainPanel, "Limitations"));
        statisticsButton.addActionListener(e -> cardLayout.show(mainPanel, "Statistics"));
        revivePetButton.addActionListener(e -> cardLayout.show(mainPanel, "RevivePet"));
        backToMenu.addActionListener(e -> {
            start = new Start();
            frame.dispose();
        });

        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.add(limitationsButton);
        panel.add(statisticsButton);
        panel.add(revivePetButton);
        panel.add(backToMenu);

        return panel;
    }

    private JPanel createLimitationsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Limitations Panel", SwingConstants.CENTER), BorderLayout.CENTER);
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
        panel.add(backButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Statistics Panel", SwingConstants.CENTER), BorderLayout.CENTER);
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
        panel.add(backButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createRevivePetPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Revive Pet Panel", SwingConstants.CENTER), BorderLayout.CENTER);
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
        panel.add(backButton, BorderLayout.SOUTH);
        return panel;
    }
}
