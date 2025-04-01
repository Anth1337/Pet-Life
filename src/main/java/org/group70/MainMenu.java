package org.group70;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * <p>
 *     This class represents the main menu or main gameplay screen. This essentially where
 *     all user actions to the pet are controlled, including feeding, restoring the pets health,
 *     and navigating to arcade games.
 * </p>
 */
public class MainMenu extends JFrame {
    private final Pet pet;
    private final JFrame frame;
    private JPanel statsPanel;
    private Timer statsTimer;
    private JProgressBar healthBar;
    private JProgressBar sleepBar;
    private JProgressBar fullnessBar;
    private JProgressBar happinessBar;
    private JPanel inventoryPanel;

    /**
     * Constructor. Initialize the pet and JPanels.
     * @param pet The user's pet.
     */
    public MainMenu(Pet pet) {
        this.pet = pet;
        this.frame = this;
        initialize();
    }

    private void initialize() {
        setTitle("Pet Life - " + pet.getName() + " the " + pet.getType());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // create main layout
        setLayout(new BorderLayout());

        // Pet sprite panel
        JPanel petPanel = new JPanel();
        petPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel petSprite = new JLabel(new ImageIcon(pet.getSpritePath()));
        petPanel.add(petSprite);
        add(petPanel, BorderLayout.CENTER);

        // Stats panel
        statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Initialize progress bars
        healthBar = createProgressBar("Health");
        sleepBar = createProgressBar("Sleep");
        fullnessBar = createProgressBar("Fullness");
        happinessBar = createProgressBar("Happiness");

        // Add progress bars to stats panel
        statsPanel.add(new JLabel("Health:"));
        statsPanel.add(healthBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Sleep:"));
        statsPanel.add(sleepBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Fullness:"));
        statsPanel.add(fullnessBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Happiness:"));
        statsPanel.add(happinessBar);

        add(statsPanel, BorderLayout.EAST);

        // commands panel (bottom)
        JPanel commandsPanel = createCommandsPanel();
        add(commandsPanel, BorderLayout.SOUTH);

        // start timer to update stats
        statsTimer = new Timer(1000, e -> updateStats());
        statsTimer.start();

        // Make the window visible
        setVisible(true);
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // create progress bars
        healthBar = createProgressBar("Health");
        sleepBar = createProgressBar("Sleep");
        fullnessBar = createProgressBar("Fullness");
        happinessBar = createProgressBar("Happiness");

        // add labels and bars
        panel.add(new JLabel("Health:"));
        panel.add(new JLabel("Sleep:"));
        panel.add(new JLabel("Fullness:"));
        panel.add(new JLabel("Happiness:"));

        panel.add(healthBar);
        panel.add(sleepBar);
        panel.add(fullnessBar);
        panel.add(happinessBar);

        return panel;
    }

    private JProgressBar createProgressBar(String name) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        bar.setString(name);
        return bar;
    }

    private JPanel createCommandsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // command buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton sleepBtn = new JButton("Sleep");
        JButton feedBtn = new JButton("Feed");
        JButton giftBtn = new JButton("Give Gift");
        JButton vetBtn = new JButton("Vet");
        JButton playBtn = new JButton("Play");
        JButton exerciseBtn = new JButton("Exercise");
        JButton arcadeBtn = new JButton("Arcade");
        JButton menuBtn = new JButton("Main Menu");

        // add action listeners
        sleepBtn.addActionListener(e -> commandSleep());
        feedBtn.addActionListener(e -> commandFeed());
        giftBtn.addActionListener(e -> commandGift());
        vetBtn.addActionListener(e -> commandVet());
        playBtn.addActionListener(e -> commandPlay());
        exerciseBtn.addActionListener(e -> commandExercise());
        arcadeBtn.addActionListener(e -> showArcadeScreen());
        menuBtn.addActionListener(e -> returnToMainMenu());

        // add buttons to panel
        buttonPanel.add(sleepBtn);
        buttonPanel.add(feedBtn);
        buttonPanel.add(giftBtn);
        buttonPanel.add(vetBtn);
        buttonPanel.add(playBtn);
        buttonPanel.add(exerciseBtn);
        buttonPanel.add(arcadeBtn);
        buttonPanel.add(menuBtn);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // create inventory panel
        inventoryPanel = new JPanel();
        updateInventoryDisplay();
        panel.add(inventoryPanel, BorderLayout.NORTH);

        return panel;
    }

    private void updateInventoryDisplay() {
        inventoryPanel.removeAll();
        inventoryPanel.setBorder(BorderFactory.createTitledBorder("Inventory"));

        for (Map.Entry<Item, Integer> entry : pet.getInventory().getItems().entrySet()) {
            JLabel itemLabel = new JLabel(entry.getKey().name() + ": " + entry.getValue());
            inventoryPanel.add(itemLabel);
        }

        inventoryPanel.revalidate();
        inventoryPanel.repaint();
    }

    private void showInventoryDialog(String type) {
        JDialog dialog = new JDialog(this, "Select " + type, true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));

        Map<Item, Integer> items = pet.getInventory().getItems();
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            Item item = entry.getKey();
            if ((type.equals("food") && item instanceof Food) ||
                    (type.equals("gift") && item instanceof Gift)) {

                JPanel itemPanel = new JPanel();
                itemPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

                JButton useButton = new JButton("Use " + item.name());
                JLabel countLabel = new JLabel("(" + entry.getValue() + ")");

                useButton.addActionListener(e -> {
                    if (pet.getInventory().useItem(item)) {
                        updateInventoryDisplay();
                        dialog.dispose();
                    }
                });

                itemPanel.add(useButton);
                itemPanel.add(countLabel);
                dialog.add(itemPanel);
            }
        }

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.add(cancelButton);

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void updateStats() {
        // update progress bars
        healthBar.setValue(pet.getHealth());
        sleepBar.setValue(pet.getSleep());
        fullnessBar.setValue(pet.getHunger());
        happinessBar.setValue(pet.getHappiness());

        // decrease stats over time
        if (pet.getState() != Pet.PetState.DEAD && pet.getState() != Pet.PetState.SLEEPING) {
            // Apply decay rates based on pet type
            pet.setSleep(Math.max(0, (int)(pet.getSleep() - pet.getType().getSleepDecayRate())));
            pet.setHunger(Math.max(0, (int)(pet.getHunger() - pet.getType().getHungerDecayRate())));
            pet.setHappiness(Math.max(0, (int)(pet.getHappiness() - pet.getType().getHappinessDecayRate())));
            
            // If sleeping, slowly restore sleep
            if (pet.getState() == Pet.PetState.SLEEPING) {
                int newSleep = Math.min(pet.getMaxSleep(), pet.getSleep() + 2);
                pet.setSleep(newSleep);
                
                // Wake up if fully rested
                if (newSleep >= pet.getMaxSleep()) {
                    pet.setState(Pet.PetState.NORMAL);
                    JOptionPane.showMessageDialog(this, pet.getName() + " has woken up!");
                }
            }
        }
    }

    // command methods
    private void commandSleep() {
        if (pet.getState() != Pet.PetState.DEAD) {
            pet.goToBed();
            JOptionPane.showMessageDialog(this, pet.getName() + " is now sleeping.");
        }
    }

    private void commandFeed() {
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        
        Inventory inventory = pet.getInventory();
        Map<Item, Integer> items = inventory.getItems();
        
        // Filter only food items
        Object[] foodItems = items.keySet().stream()
                .filter(item -> item instanceof Food)
                .toArray();
                
        if (foodItems.length == 0) {
            JOptionPane.showMessageDialog(this, "No food items available!");
            return;
        }

        Food selectedFood = (Food) JOptionPane.showInputDialog(
            this,
            "Choose food to give to " + pet.getName(),
            "Feed Pet",
            JOptionPane.QUESTION_MESSAGE,
            null,
            foodItems,
            foodItems[0]
        );

        if (selectedFood != null && inventory.useItem(selectedFood)) {
            pet.useItem(selectedFood);
            JOptionPane.showMessageDialog(this, pet.getName() + " enjoyed the " + selectedFood.name() + "!");
        }
    }

    private void commandGift() {
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        
        Inventory inventory = pet.getInventory();
        Map<Item, Integer> items = inventory.getItems();
        
        // Filter only gift items
        Object[] giftItems = items.keySet().stream()
                .filter(item -> item instanceof Gift)
                .toArray();
                
        if (giftItems.length == 0) {
            JOptionPane.showMessageDialog(this, "No gifts available!");
            return;
        }

        Gift selectedGift = (Gift) JOptionPane.showInputDialog(
            this,
            "Choose a gift to give to " + pet.getName(),
            "Give Gift",
            JOptionPane.QUESTION_MESSAGE,
            null,
            giftItems,
            giftItems[0]
        );

        if (selectedGift != null && inventory.useItem(selectedGift)) {
            pet.useItem(selectedGift);
            JOptionPane.showMessageDialog(this, pet.getName() + " loved the " + selectedGift.name() + "!");
        }
    }

    private void commandVet() {
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        
        if (!pet.vetAvailable) {
            JOptionPane.showMessageDialog(this, "The vet is not available right now. Try again later!");
            return;
        }
        
        pet.takeToVet();
        pet.vetAvailable = false;
        JOptionPane.showMessageDialog(this, pet.getName() + " has been treated by the vet!");
        
        // Start a timer to make vet available again after 5 minutes
        Timer vetTimer = new Timer(300000, e -> {
            pet.vetAvailable = true;
            ((Timer)e.getSource()).stop();
        });
        vetTimer.start();
    }

    private void commandPlay() {
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        setVisible(false);
        new Arcade(pet, this);
    }

    private void commandExercise() {
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        
        pet.exercise();
        JOptionPane.showMessageDialog(this, pet.getName() + " got some exercise!");
    }

    private void showArcadeScreen() {
        setVisible(false);
        new Arcade(pet, this);
    }

    private void returnToMainMenu() {
        statsTimer.stop();
        dispose();
        new Start();
    }
}
