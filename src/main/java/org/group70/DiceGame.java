package org.group70;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;
import java.awt.*;

/**
 * <p>
 *     This class represents a game the user can play with their pet in which the
 *     player rolls two dice against a dealer (random) dice roll and the winner is whomever
 *     has the higher dice total. The reward is double the players bet amount.
 * </p>
 */
public class DiceGame implements ArcadeController {
    private final Random random = new Random();
    private final JFrame gameFrame;
    private int playerWins = 0;
    private int dealerWins = 0;
    private final int ROUNDS_TO_WIN = 3;
    private Item betItem;

    /**
     * Constructor. Creates the frame for the minigame.
     */
    public DiceGame() {
        gameFrame = new JFrame("Dice Game");
        gameFrame.setSize(400, 400);
        gameFrame.setLocationRelativeTo(null);
    }

    private boolean placeBet(Pet pet) {
        Object[] options = pet.getInventory().getItems().keySet().toArray();
        if (options.length == 0) {
            JOptionPane.showMessageDialog(gameFrame, "You need items in your inventory to play!");
            return false;
        }

        betItem = (Item) JOptionPane.showInputDialog(
            gameFrame,
            "Choose an item to bet (win double, lose item):",
            "Place Your Bet",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (betItem == null) {
            return false;
        }

        // Check if player has the item
        if (!pet.getInventory().useItem(betItem)) {
            JOptionPane.showMessageDialog(gameFrame, "You don't have that item anymore!");
            return false;
        }

        return true;
    }

    @Override
    public String getGameName() {
        return "Dice Game";
    }

    @Override
    public String getGameDescription() {
        return "Roll two dice against the dealer. First to win " + ROUNDS_TO_WIN + " rounds wins the game! Bet items to win double!";
    }

    /**
     * Constructs the buttons and all actions related to the minigame.
     * @param pet The player's pet.
     */
    @Override
    public void playGame(Pet pet) {
        if (!placeBet(pet)) {
            gameFrame.dispose();
            return;
        }

        gameFrame.getContentPane().removeAll();
        playerWins = 0;
        dealerWins = 0;

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Pet sprite panel
        JPanel petPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel petSprite = new JLabel(new ImageIcon(pet.getSpritePath()));
        petPanel.add(petSprite);
        mainPanel.add(petPanel);

        // Score panel
        JPanel scorePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel winsLabel = new JLabel("Player Wins: 0 | Dealer Wins: 0");
        scorePanel.add(winsLabel);

        // Dice results panel
        JPanel dicePanel = new JPanel();
        dicePanel.setLayout(new BoxLayout(dicePanel, BoxLayout.Y_AXIS));
        JLabel playerDiceLabel = new JLabel("Your dice: ");
        JLabel dealerDiceLabel = new JLabel("Dealer dice: ");
        JLabel resultLabel = new JLabel("");

        playerDiceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        dealerDiceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dicePanel.add(playerDiceLabel);
        dicePanel.add(Box.createVerticalStrut(10));
        dicePanel.add(dealerDiceLabel);
        dicePanel.add(Box.createVerticalStrut(10));
        dicePanel.add(resultLabel);

        // Roll button
        JButton rollButton = new JButton("Roll Dice");
        rollButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rollButton.addActionListener(e -> {
            // Player's roll
            int playerDice1 = rollDice();
            int playerDice2 = rollDice();
            int playerTotal = playerDice1 + playerDice2;
            playerDiceLabel.setText(String.format("Your dice: %d + %d = %d",
                    playerDice1, playerDice2, playerTotal));

            // Dealer's roll
            int dealerDice1 = rollDice();
            int dealerDice2 = rollDice();
            int dealerTotal = dealerDice1 + dealerDice2;
            dealerDiceLabel.setText(String.format("Dealer dice: %d + %d = %d",
                    dealerDice1, dealerDice2, dealerTotal));

            // Determine winner
            if (playerTotal > dealerTotal) {
                playerWins++;
                resultLabel.setText("You win this round!");
            } else if (dealerTotal > playerTotal) {
                dealerWins++;
                resultLabel.setText("Dealer wins this round!");
            } else {
                resultLabel.setText("It's a tie!");
            }

            winsLabel.setText(String.format("Player Wins: %d | Dealer Wins: %d",
                    playerWins, dealerWins));

            // Check if game is over
            if (playerWins >= ROUNDS_TO_WIN || dealerWins >= ROUNDS_TO_WIN) {
                rollButton.setEnabled(false);
                if (playerWins >= ROUNDS_TO_WIN) {
                    resultLabel.setText("Congratulations! You've won the game!");
                    // Add double the bet item
                    pet.getInventory().addItem(betItem, 2);
                    JOptionPane.showMessageDialog(gameFrame, "You won double your bet!");
                } else {
                    resultLabel.setText("Game Over! Dealer wins the game!");
                    JOptionPane.showMessageDialog(gameFrame, "You lost your bet!");
                }
            }
        });

        // Exit button
        JButton exitButton = new JButton("Return");
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> gameFrame.dispose());

        mainPanel.add(scorePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(dicePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(rollButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(exitButton);

        gameFrame.add(mainPanel);
        gameFrame.setVisible(true);
    }

    /**
     * @return a random number from 1 to 6, representing a die roll.
     */
    private int rollDice() {
        return random.nextInt(6) + 1;
    }
}
