package org.group70;

import java.util.Random;

/**
 * <p>
 *     This class represents a game the user can play with their pet in which the
 *     player rolls two dice against a dealer (random) dice roll and the winner is whomever
 *     has the higher dice total. The reward is double the players bet.
 * </p>
 */

public class DiceGame implements ArcadeController {
    private int[] dealerDice = new int[2];
    private int[] playerDice = new int[2];
    // private Item reward;
    private Pet playerPet;

    private String betItemName;
    private int betAmount;
    private boolean bettingFood;

    private final Random rand = new Random();

    public DiceGame(Pet pet) {
        this.playerPet = pet;
    }

    public void placeBet(String itemName, int amount, boolean isFood) {
        this.betItemName = itemName;
        this.betAmount = amount;
        this.bettingFood = isFood;
    }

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
            // reward = generateItem(betItemName, rewardCount, bettingFood);

            increasePetHappiness(10); // Optional reward for winning
        } else {
            System.out.println("You lose! Better luck next time.");
            // reward = null;
        }
    }

    /*
    private Item generateItem(String name, int count, boolean isFood) {
        // Placeholder logic – actual game would use item factory or inventory ref
        if (isFood) {
            return new Food(name, 10 * count);  // 10 heal per item
        } else {
            return new Gift(name, 8 * count);   // 8 joy per item
        }
    }
    */
    @Override
    public void reward() {
        return;
    }

    @Override
    public void increasePetHappiness(int amount) {
        playerPet.setHappiness(amount);
    }

    @Override
    public void setRewardAmount(int amount) {
        this.betAmount = amount;  // fallback
    }
}

