package org.group70;

import java.util.Random;

/**
 * <p>
 *     This class represents a game the user can play with their pet in which the
 *     player rolls two dice against a dealer (random) dice roll and the winner is whomever
 *     has the higher dice total. The reward is double the players bet.
 * </p>
 */
public class DiceGame {

    /**
     * @return The sum of two die rolls.
     */
    private int rollTwoDice() {
        Random r = new Random();
        int die1 = r.nextInt(6) + 1;
        int die2 = r.nextInt(6) + 1;
        return die1 + die2;
    }
}
