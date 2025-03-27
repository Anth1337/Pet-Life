package org.group70;

public interface ArcadeController {
    /**
     * Run the minigame logic.
     */
    void playGame();

    /**
     * Return the item reward from the game (e.g. Food or Gift).
     * This can be null if the game gives no item.
     */
    Item reward();

    /**
     * Increase the pet’s happiness as a result of playing the game.
     * @param amount how much to increase
     */
    void increasePetHappiness(int amount);

    /**
     * Set a base reward multiplier or score (optional depending on game logic).
     * @param amount base reward amount
     */
    void setRewardAmount(int amount);
}
