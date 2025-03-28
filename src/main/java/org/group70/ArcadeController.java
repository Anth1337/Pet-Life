package org.group70;

public interface ArcadeController {
    /**
     * Run the minigame logic.
     * @param pet The player's pet.
     */
    void playGame(Pet pet);

    /**
     * @return The name of the minigame.
     */
    String getGameName();

    /**
     * @return A short description of the minigame.
     */
    String getGameDescription();
}
