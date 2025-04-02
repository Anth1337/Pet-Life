package org.group70;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * @author Anthony Stefaunto, Campbell Carlisle, Marcu Andriuca
 * The main entry point for the Pet Life game.
 * This class creates the initial menu and handles game initialization.
 */
public class Start {
    private JFrame frame;
    private static Music backgroundMusic;
    private Settings settings;
    private PetSelecter selectPet;
    private PetType type;

    /**
     * Constructor that initializes the game components.
     */
    public Start() {
        // Load or create settings
        File settingsFile = new File("src/main/java/org/group70/JsonFiles/settings.json");
        settings = settingsFile.exists() ? new Settings(settingsFile) : new Settings();        
        createMainMenu();
    }

    /**
     * Creates and displays the main menu of the game.
     */
    private void createMainMenu() {
        frame = new JFrame("Pet Life");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);

        // Create main panel with vertical box layout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add title label
        JLabel titleLabel = new JLabel("Pet Life");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        //Add Developer Title
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel DeveloperLabel = new JLabel("Created by Team 70: Anthony, Campbell, Marcu, Ian, Armin CS2212 Winter 2025");
        DeveloperLabel.setFont(new Font("Arial", Font.BOLD, 10));
        bottomPanel.add(DeveloperLabel);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Create buttons
        addMenuButton(mainPanel, "New Game", this::startNewGame);
        addMenuButton(mainPanel, "Load Game", this::loadGame);
        addMenuButton(mainPanel, "Tutorial", this::showTutorial);
        addMenuButton(mainPanel, "Parental Controls", this::showParentalControls);
        addMenuButton(mainPanel, "Settings", this::showSettings);
        addMenuButton(mainPanel, "Exit", () -> System.exit(0));

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void addMenuButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 40));
        button.addActionListener((ActionEvent e) -> action.run());
        button.setFocusable(false);
        panel.add(button);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    private void startNewGame() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        String name = JOptionPane.showInputDialog(frame, "Enter your pet's name:");
        if (name == null || name.trim().isEmpty()) return;
    
        PetSelecter selectPet = new PetSelecter(frame);
        selectPet.setVisible(true);
        type = selectPet.getPetType();
    
        if (type != null) {
            Pet pet = new Pet(name, type);
    
            Object[] options = {"Save 1", "Save 2", "Save 3"};
            String selected = (String) JOptionPane.showInputDialog(
                frame,
                "Choose a save slot to save your new game:",
                "Save Game",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
            );
    
            if (selected != null) {
                int saveSlot = Character.getNumericValue(selected.charAt(selected.length() - 1));
                SaveManager.saveFromStart(saveSlot, pet, pet.getInventory());
                JOptionPane.showMessageDialog(frame, "New game saved in slot " + saveSlot);
            }
    
            new MainMenu(pet);
            frame.dispose();
        }
    }
    
    private void loadGame() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        Object[] options = {"Save 1", "Save 2", "Save 3"};
        String selected = (String) JOptionPane.showInputDialog(
            frame,
            "Choose a save slot:",
            "Load Game",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );
    
        if (selected != null) {
            int saveSlot = Character.getNumericValue(selected.charAt(selected.length() - 1));
            SaveManager.SaveData data = SaveManager.loadFromStart(saveSlot);
    
            if (data != null && data.pet != null) {
                new MainMenu(data.pet);
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Save file not found or invalid.");
            }
        }
    }
    
    private void showTutorial() {
        JOptionPane.showMessageDialog(frame,
            """
            Welcome to Pet Life!
            
            1. Create or load a pet
            2. Keep your pet healthy by:
<<<<<<< HEAD
               - Feeding it regularly
               - Making sure it gets enough sleep
               - Playing games and giving gifts
               - Taking it to the vet when needed
            3. Make sure your pets stats dont drop too low or they may get upset at you
            4. Play arcade games to earn rewards
            5. Use parental controls to manage playtime, revive pets, and check playtime statistics
=======
               - Feeding it regularly (F)
               - Making sure it gets enough sleep (S)
               - Playing games (P) and giving gifts (G)
               - Taking it to the vet (V) when needed
               - Exercising (E) to maintain health
            3. Play arcade games (A) to earn rewards
            4. Use parental controls to manage playtime
            5. Save your game (Ctrl+S) regularly
            6. Return to main menu (ESC) anytime
            
            Keyboard Shortcuts:
            - S: Sleep
            - F: Feed
            - G: Give Gift
            - V: Vet
            - P: Play
            - E: Exercise
            - A: Arcade
            - Ctrl+S: Save Game
            - ESC: Main Menu
>>>>>>> 3d8449ca443c08a7ec1c9ac45e67ffd3e6698581
            
            Have fun!
            """,
            "Tutorial",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showParentalControls() {
        ParentalControlsUI cotnrols = new ParentalControlsUI();
        frame.dispose();
    }

    private void showSettings() {
        JDialog settingsDialog = new JDialog(frame, "Settings", true);
        settingsDialog.setSize(300, 200);
        settingsDialog.setLocationRelativeTo(frame);

        JPanel settingsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Volume slider
        JSlider volumeSlider = new JSlider(0, 100, settings.volume);
        volumeSlider.setMajorTickSpacing(20);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        
        // Music toggle
        JCheckBox musicToggle = new JCheckBox("Background Music", settings.music);
        
        // Save button
        JButton saveButton = new JButton("Save Settings");
        saveButton.addActionListener(e -> {
            settings.updateSettings(volumeSlider.getValue(), true, musicToggle.isSelected());
            backgroundMusic.applySettings();
            settingsDialog.dispose();
        });

        settingsPanel.add(new JLabel("Volume:"));
        settingsPanel.add(volumeSlider);
        settingsPanel.add(musicToggle);
        settingsPanel.add(saveButton);

        settingsDialog.add(settingsPanel);
        settingsDialog.setVisible(true);
    }
    /**
     * Main method to start the game.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        ParentalControls.updateSessionCount();
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Initialize background music
        backgroundMusic = new Music();

        // Start the game on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new Start();
        });
    }
} 