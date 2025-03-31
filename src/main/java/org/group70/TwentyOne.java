package org.group70;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 * This class represents a blackjack-style minigame in which the player can win items for their pet.
 */
public class TwentyOne implements ArcadeController {
    private final JFrame gameFrame;
    private final Random random = new Random();
    private ArrayList<Integer> playerHand;
    private ArrayList<Integer> dealerHand;
    private Arcade returnArcade;

    /**
     * Constructor. Initialize JFrame.
     */
    public TwentyOne() {
        gameFrame = new JFrame("Twenty One");
        gameFrame.setSize(400, 300);
        gameFrame.setLocationRelativeTo(null);
    }

    /**
     * @return The name of the game.
     */
    @Override
    public String getGameName() {
        return "Twenty One";
    }

    /**
     * @return A short description of the minigame.
     */
    @Override
    public String getGameDescription() {
        return "Get closer to 21 than the dealer without going over!";
    }

    /**
     * Run the minigame logic.
     * <p>
     *     Click a series of buttons to trigger specific actions such as stand, hit, or exit.
     * </p>
     * @param pet The player's pet.
     */
    @Override
    public void playGame(Pet pet) {
        gameFrame.getContentPane().removeAll();
        initializeGame();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel playerLabel = new JLabel("Your Hand: " + getHandString(playerHand) + " (Total: " + getHandTotal(playerHand) + ")");
        JLabel dealerLabel = new JLabel("Dealer Shows: " + dealerHand.get(0));

        JButton hitButton = new JButton("Hit");
        JButton standButton = new JButton("Stand");
        JLabel resultLabel = new JLabel("");

        hitButton.addActionListener(e -> {
            playerHand.add(drawCard());
            playerLabel.setText("Your Hand: " + getHandString(playerHand) + " (Total: " + getHandTotal(playerHand) + ")");

            if (getHandTotal(playerHand) > 21) {
                hitButton.setEnabled(false);
                standButton.setEnabled(false);
                resultLabel.setText("Bust! You lose!");
            }
        });

        standButton.addActionListener(e -> {
            hitButton.setEnabled(false);
            standButton.setEnabled(false);

            // Dealer's turn
            while (getHandTotal(dealerHand) < 17) {
                dealerHand.add(drawCard());
            }

            dealerLabel.setText("Dealer Hand: " + getHandString(dealerHand) + " (Total: " + getHandTotal(dealerHand) + ")");

            int playerTotal = getHandTotal(playerHand);
            int dealerTotal = getHandTotal(dealerHand);

            if (dealerTotal > 21 || playerTotal > dealerTotal) {
                resultLabel.setText("You win! Earned a toy!");
                pet.getInventory().addItem(new Gift("Ball", 15), 1);
            } else if (playerTotal == dealerTotal) {
                resultLabel.setText("Push! It's a tie!");
            } else {
                resultLabel.setText("Dealer wins! Try again!");
            }
        });

        JButton exitButton = new JButton("Return");
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnArcade = new Arcade();
                gameFrame.dispose();
            }
        });

        mainPanel.add(playerLabel);
        mainPanel.add(dealerLabel);
        mainPanel.add(hitButton);
        mainPanel.add(standButton);
        mainPanel.add(resultLabel);
        mainPanel.add(exitButton);

        gameFrame.add(mainPanel);
        gameFrame.setVisible(true);
    }

    /**
     * Initializes a new card set for both the player and dealer.
     */
    private void initializeGame() {
        playerHand = new ArrayList<>();
        dealerHand = new ArrayList<>();

        // Initial cards
        playerHand.add(drawCard());
        playerHand.add(drawCard());
        dealerHand.add(drawCard());
        dealerHand.add(drawCard());
    }

    /**
     * Draw a random card.
     * @return The card drawn.
     */
    private int drawCard() {
        return Math.min(10, random.nextInt(13) + 1);
    }

    /**
     * Calculates the hand total.
     * @param hand The current hand.
     * @return The integer total of the current hand.
     */
    private int getHandTotal(ArrayList<Integer> hand) {
        int total = 0;
        for (int card : hand) {
            total += card;
        }
        return total;
    }

    private String getHandString(ArrayList<Integer> hand) {
        return hand.toString();
    }
}