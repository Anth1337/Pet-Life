package org.group70;

import java.io.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

/**
 * A simple Parental Controls UI that:
 * 1. Checks the parent password from parentalControls.json.
 * 2. Lets the parent view/edit time restrictions (playTimeRestrictionsEnabled and allowedPlayTime).
 * 3. Lets the parent view/reset the game statistics.
 * 4. Lets the parent revive a pet in a chosen save slot (only if the pet is dead).
 * 5. Enforces playtime restrictions by checking current time and forcing access to the Limitations panel if play is not allowed.
 */
public class ParentalControlsUI {

    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // Reference to the ParentalControls model (reads/writes JSON)
    private ParentalControls parentalControls;

    // UI components for "Limitations" panel
    private JCheckBox enableRestrictionsCheckbox;
    private JTextField allowedTimeField;
    private JButton saveLimitationsButton;

    // UI components for "Statistics" panel
    private JLabel totalPlaytimeLabel;
    private JLabel averageSessionLabel;
    private JLabel sessionCountLabel;
    private JButton resetStatsButton;

    // UI components for "Revive Pet" panel
    private JTextField slotField;
    private JButton reviveButton;

    public ParentalControlsUI() {
        // Load JSON data into the model using the static factory method.
        parentalControls = ParentalControls.loadInstance();

        frame = new JFrame("Parental Controls");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add screens to the CardLayout
        mainPanel.add(createPasswordScreen(),  "PasswordScreen");
        mainPanel.add(createMainMenu(),         "MainMenu");
        mainPanel.add(createLimitationsPanel(), "Limitations");
        mainPanel.add(createStatisticsPanel(),  "Statistics");
        mainPanel.add(createRevivePetPanel(),   "RevivePet");

        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Enforce playtime restrictions upon startup.
    if (!isWithinAllowedTime()) {
        JOptionPane.showMessageDialog(
            SwingUtilities.getWindowAncestor(mainPanel),
            "Your allowed play time has expired. Please log in to Parental Controls to adjust settings.",
            "Play Time Restricted",
            JOptionPane.WARNING_MESSAGE
        );
        
        // Then switch to the login screen
        SwingUtilities.invokeLater(() -> {
            cardLayout.show(mainPanel, "PasswordScreen");
        });}
    }

    /**
     * Checks if the current time is within the allowed play time.
     * Expected format for allowedTime: "HH:mm-HH:mm" (e.g., "08:00-22:00")
     */
    public boolean isWithinAllowedTime() {
        String allowed = parentalControls.allowedPlayTime;
        try {
            String[] parts = allowed.split("-");
            if (parts.length != 2) return true; // default allow if format is invalid
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime start = LocalTime.parse(parts[0], formatter);
            LocalTime end = LocalTime.parse(parts[1], formatter);
            LocalTime now = LocalTime.now();

            // If allowed period spans midnight:
            if (end.isBefore(start)) {
                return !now.isBefore(start) || !now.isAfter(end);
            } else {
                return (now.equals(start) || now.isAfter(start)) && (now.equals(end) || now.isBefore(end));
            }
        } catch (Exception e) {
            // If any exception occurs, default to allow play
            return true;
        }
    }

    /**
     * Screen where parent enters the password.
     */
    private JPanel createPasswordScreen() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel label = new JLabel("Please enter the password to access the Parental Controls:");
        panel.add(label, gbc);

        gbc.gridy++;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        gbc.gridy++;
        JButton loginButton = new JButton("Enter");
        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String input = new String(passwordField.getPassword());
            if (parentalControls.checkPassword(input)) {
                // If correct, show the main menu
                cardLayout.show(mainPanel, "MainMenu");
            } else {
                JOptionPane.showMessageDialog(
                    frame,
                    "Incorrect Password",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> {
            frame.dispose();
            SwingUtilities.invokeLater(() -> new Start());
        });

        return panel;
    }

    /**
     * Main menu of the Parental Controls.
     */
    private JPanel createMainMenu() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));

        JButton limitationsButton = new JButton("Limitations");
        JButton statisticsButton = new JButton("Statistics");
        JButton revivePetButton  = new JButton("Revive Pet");
        JButton exitButton       = new JButton("Back to Main Menu");

        limitationsButton.addActionListener(e -> cardLayout.show(mainPanel, "Limitations"));
        statisticsButton.addActionListener(e  -> cardLayout.show(mainPanel, "Statistics"));
        revivePetButton.addActionListener(e   -> cardLayout.show(mainPanel, "RevivePet"));
        exitButton.addActionListener(e -> {
            frame.dispose();
            SwingUtilities.invokeLater(() -> new Start());
        });

        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.add(limitationsButton);
        panel.add(statisticsButton);
        panel.add(revivePetButton);
        panel.add(exitButton);

        return panel;
    }

    /**
     * Panel for viewing and editing time restrictions.
     */
    private JPanel createLimitationsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Limitations Settings", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // Checkbox for enabling/disabling restrictions
        enableRestrictionsCheckbox = new JCheckBox("Enable Playtime Restrictions");
        enableRestrictionsCheckbox.setSelected(parentalControls.playTimeRestrictionsEnabled);
        gbc.gridy++;
        panel.add(enableRestrictionsCheckbox, gbc);

        // Text field for allowed play time
        gbc.gridy++;
        gbc.gridwidth = 1;
        JLabel timeLabel = new JLabel("Allowed Play Time (HH:MM-HH:MM): ");
        panel.add(timeLabel, gbc);

        gbc.gridx = 1;
        allowedTimeField = new JTextField(15);
        allowedTimeField.setText(parentalControls.allowedPlayTime);
        panel.add(allowedTimeField, gbc);

        // Save button
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        saveLimitationsButton = new JButton("Save Changes");
        panel.add(saveLimitationsButton, gbc);

        saveLimitationsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentalControls.playTimeRestrictionsEnabled = enableRestrictionsCheckbox.isSelected();
                parentalControls.allowedPlayTime = allowedTimeField.getText().trim();
                // Persist changes to the JSON file
                parentalControls.saveToFile();

                JOptionPane.showMessageDialog(
                    frame,
                    "Limitations saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                cardLayout.show(mainPanel, "MainMenu");
            }
        });

        // Back button
        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }

    /**
     * Panel that displays and allows resetting of game statistics.
     */
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Statistics", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridwidth = 1;
        gbc.gridy++;

        totalPlaytimeLabel   = new JLabel("Total Playtime: " + parentalControls.statistics.totalMinutes + " mins");
        averageSessionLabel  = new JLabel("Average Session: " + parentalControls.statistics.averageMinutes + " mins");
        sessionCountLabel    = new JLabel("Session Count: " + parentalControls.statistics.sessionCount);

        panel.add(totalPlaytimeLabel, gbc);

        gbc.gridy++;
        panel.add(averageSessionLabel, gbc);

        gbc.gridy++;
        panel.add(sessionCountLabel, gbc);

        // Reset statistics button
        gbc.gridy++;
        resetStatsButton = new JButton("Reset Statistics");
        panel.add(resetStatsButton, gbc);
        resetStatsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentalControls.resetPlaytime();
                totalPlaytimeLabel.setText("Total Playtime: " + parentalControls.statistics.totalMinutes + " mins");
                averageSessionLabel.setText("Average Session: " + parentalControls.statistics.averageMinutes + " mins");
                sessionCountLabel.setText("Session Count: " + parentalControls.statistics.sessionCount);

                JOptionPane.showMessageDialog(
                    frame,
                    "Statistics reset to 0",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Back button
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }

    /**
     * Panel that allows the parent to revive a pet in a chosen save slot.
     * The revival will only occur if the pet is dead.
     */
    private JPanel createRevivePetPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Revive Pet", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        JLabel slotLabel = new JLabel("Enter Save Slot # (e.g. 1, 2, or 3):");
        panel.add(slotLabel, gbc);

        gbc.gridx = 1;
        slotField = new JTextField(5);
        panel.add(slotField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        reviveButton = new JButton("Revive");
        panel.add(reviveButton, gbc);

        reviveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int slot = Integer.parseInt(slotField.getText().trim());
                    boolean success = parentalControls.revivePet(slot);
                    if (success) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Pet in save " + slot + " revived successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Failed to revive pet in save " + slot + ". It may already be alive.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Invalid slot number. Please enter an integer (1, 2, or 3).",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(ev -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ParentalControlsUI::new);
    }
}
