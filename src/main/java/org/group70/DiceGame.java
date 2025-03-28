package org.group70;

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
    private int[] dealerDice = new int[2];
    private int[] playerDice = new int[2];
    private Item reward;
    private Pet playerPet;

    private String betItemName;
    private int betAmount;
    private boolean bettingFood;

    private final Random rand = new Random();

    /**
     * Constructor. Calls on the player's pet.
     * @param pet The player's pet.
     */
    public DiceGame(Pet pet) {
        this.playerPet = pet;
    }

    /**
     * Places a bet specified by the user.
     * @param itemName The name of the item.
     * @param amount The amount of the item in the bet.
     * @param isFood Determines whether the item is food or a gift.
     */
    public void placeBet(String itemName, int amount, boolean isFood) {
        this.betItemName = itemName;
        this.betAmount = amount;
        this.bettingFood = isFood;
    }

    /**
     * Rolls dice and stores the reward in the pet's inventory.
     */
    @Override
    public void playGame() {
        // Roll dice
        dealerDice[0] = rand.nextInt(6) + 1;
        dealerDice[1] = rand.nextInt(6) + 1;
        playerDice[0] = rand.nextInt(6) + 1;
        playerDice[1] = rand.nextInt(6) + 1;

        int dealerTotal = dealerDice[0] + dealerDice[1];
        int playerTotal = playerDice[0] + playerDice[1];

        System.out.println("Dealer rolled: " + dealerTotal);
        System.out.println("You rolled: " + playerTotal);

        if (playerTotal > dealerTotal) {
            System.out.println("You win! You get double your bet as a reward.");

            int rewardCount = betAmount * 2;
            reward = generateItem(betItemName, rewardCount, bettingFood);

            increasePetHappiness(10); // Optional reward for winning
        } else {
            System.out.println("You lose! Better luck next time.");
            // reward = null;
        }
    }


    /**
     * Interacts the inventory to select an item from it.
     * @param name The name of the item.
     * @param count The number of the selected item.
     * @param isFood Determines if the item is a gift or food.
     * @return The item to be used.
     */
    private Item generateItem(String name, int count, boolean isFood) {
        // inventory logic needed
        return new Gift("", 0);
    }

    /**
     * @return The reward for winning the dice game.
     */
    @Override
    public Item reward() {
        return new Gift("", 0);
    }

    /**
     * Changes the pets happiness if the player wins
     * @param amount How much to increase.
     */
    @Override
    public void increasePetHappiness(int amount) {
        playerPet.setHappiness(amount);
    }

    /**
     * Sets the amount for the reward.
     * @param amount The base reward amount.
     */
    @Override
    public void setRewardAmount(int amount) {
        this.betAmount = amount;  // fallback
    }
}

