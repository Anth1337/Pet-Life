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
    private final Timer statsTimer;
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
        setTitle("Pet Life - " + pet.getName() + " the " + pet.getType());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // create main layout
        setLayout(new BorderLayout());

        // stats panel (top)
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.NORTH);

        // pet view panel (center)
        JPanel petPanel = createPetPanel();
        add(petPanel, BorderLayout.CENTER);

        // commands panel (bottom)
        JPanel commandsPanel = createCommandsPanel();
        add(commandsPanel, BorderLayout.SOUTH);

        // start timer to update stats
        statsTimer = new Timer(1000, e -> updateStats());
        statsTimer.start();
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
        return bar;
    }

    private JPanel createPetPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        // TODO: Add pet sprite
        return panel;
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
        feedBtn.addActionListener(e -> showInventoryDialog("food"));
        giftBtn.addActionListener(e -> showInventoryDialog("gift"));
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
            pet.setSleep(pet.getSleep() - 1);
            pet.setHunger(pet.getHunger() - 1);
            pet.setHappiness(pet.getHappiness() - 1);
        }
    }

    // command methods
    private void commandSleep() {
        // TODO: Implement sleep command
    }

    private void commandFeed() {
        // TODO: Implement feed command
    }

    private void commandGift() {
        // TODO: Implement gift command
    }

    private void commandVet() {
        // TODO: Implement vet command
    }

    private void commandPlay() {
        // TODO: Implement play command
    }

    private void commandExercise() {
        // TODO: Implement exercise command
    }

    private void showArcadeScreen() {
        // create arcade screen object
    }

    private void returnToMainMenu() {
        statsTimer.stop();
        dispose();
        // Create Start Object
    }
}
