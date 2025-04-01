package org.group70;

/**
 * Stores the attributes of the virtual pet.
 * <p>
 * This class operates on the attributes using various methods.
 * Pet actions can be invoked by calling on these methods.
 * </p>
 */
public class Pet {
    // Basic Stats
    private String name;
    private PetType type;
    private final Inventory inventory;

    // Health Stats
    private int health;
    private int maxHealth;

    // Sleep stats
    private int sleep;
    private int maxSleep;
    private double sleepDecayRate;

    // Hunger Stats
    private int hunger;
    private int maxHunger;
    private double hungerDecayRate;

    // Happiness Stats
    private int happiness;
    private int maxHappiness;
    private double happinessDecayRate;

    // Event stats
    private PetState state;
    public boolean vetAvailable;
    public boolean playAvailable;

    // Game stats
    private int score;

    /**
     * Represents the possible states of the pet.
     */
    public enum PetState {
        NORMAL, SLEEPING, HUNGRY, ANGRY, DEAD
    }

    /**
     * Default Constructor. Create a new pet from start menu.
     * @param name The name the user wants to call the pet.
     * @param type The type of pet from the PetType class.
     */
    public Pet(String name, PetType type) {
        this.name = name;
        this.type = type;

        // Set to initial state
        this.state = PetState.NORMAL;

        // Initialize pet type stats
        this.maxHealth = type.getMaxHealth();
        this.maxSleep = type.getMaxSleep();
        this.maxHunger = type.getMaxHunger();
        this.maxHappiness = type.getMaxHappiness();
        this.sleepDecayRate = type.getSleepDecayRate();
        this.hungerDecayRate = type.getHungerDecayRate();
        this.happinessDecayRate = type.getHappinessDecayRate();

        // Set current values to maximum values
        this.health = maxHealth;
        this.sleep = maxSleep;
        this.hunger = maxHunger;
        this.happiness = maxHappiness;

        this.inventory = new Inventory();
        vetAvailable = true;
        playAvailable = true;
    }

    /**
     * Updates the pet's state based on current statistics.
     */
    private void updateState() {
        // Amount of health to decrease by
        final int healthPenalty = 10;

        // Handle death first (highest priority)
        if (health <= 0) {
            setState(PetState.DEAD);
            return;
        }

        // Check sleep
        if (sleep <= 0 && state != PetState.SLEEPING) {
            // Apply health penalty and enter sleep state
            health -= healthPenalty;
            if (health <= 0) {
                setState(PetState.DEAD);
                return;
            }
            setState(PetState.SLEEPING);
            return;
        }

        // Check if pet is hungry
        if (state != PetState.SLEEPING && hunger <= 0) {
            setState(PetState.HUNGRY);
            // Decrease health while hungry
            health -= healthPenalty;
            if (health <= 0) {
                setState(PetState.DEAD);
                return;
            }
            return;
        }

        // Check if pet should be angry
        if (happiness <= 0 && state != PetState.SLEEPING) {
            setState(PetState.ANGRY);
            return;
        }

        // Exit hunger state if fullness above zero
        if (state == PetState.HUNGRY && hunger > 0) {
            setState(PetState.NORMAL);
        }

        // Exit angry state if happiness above half max
        if (state == PetState.ANGRY && happiness > (maxHappiness / 2)) {
            setState(PetState.NORMAL);
        }
    }

    /**
     * Changes the state of the pet.
     * @param newState The pet state to be changed to.
     */
    public void setState(PetState newState) {
        this.state = newState;
    }

    /**
     * Changes the pet state to sleeping.
     */
    public void goToBed() {
        setState(PetState.SLEEPING);
    }

    /**
     * Gives an item to the pet, increasing one or various stats.
     * @param item The type of item(food or gift).
     */
    public void useItem(Item item) {
        // Update stats based on item type
        health += item.healthRestore();
        hunger += item.hungerRestore();
        happiness += item.happinessRestore();

        if (health > maxHealth) health = maxHealth;
        if (hunger > maxHunger) hunger = maxHunger;
        if (happiness > maxHappiness) happiness = maxHappiness;

        updateState();
    }

    /*
    public void play() {

    }
     */

    /**
     * Takes the pet for a walk.
     */
    public void exercise() {
        // Benefits/Drawbacks of exercising. Subject to balancing
        final int sleepCost = 10;
        final int hungerCost = 5;
        final int healthGain = 10;

        sleep -= sleepCost;
        if(sleep < 0) sleep = 0;

        hunger -= hungerCost;
        if(hunger < 0) hunger = 0;

        health += healthGain;
        if(health > maxHealth) health = maxHealth;

    }

    /**
     * Takes the pet to the vet to increase health.
     *
     * @return true if command was successful, false otherwise
     */
    public void takeToVet() {
        final int healValue = 50;
        health += healValue;
        if (health > maxHealth) health = maxHealth;
    }

    /**
     * Revives the pet to full health. Only accessible to parents.
     */
    public void revivePet() {
        this.health = maxHealth;
        this.sleep = maxSleep;
        this.hunger = maxHunger;
        this.happiness = maxHappiness;
        this.state = PetState.NORMAL;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PetType getType() {
        return type;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getSleep() {
        return sleep;
    }

    public int getMaxSleep() {
        return maxSleep;
    }

    public int getHunger() {
        return hunger;
    }

    public int getMaxHunger() {
        return maxHunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getMaxHappiness() {
        return maxHappiness;
    }

    public PetState getState() {
        return state;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public void setSleep(int sleep) { this.sleep = sleep; }

    public void setHunger(int hunger) { this.hunger = hunger; }

    /**
     * Gets the sprite path for the current pet state and type.
     * @return The path to the sprite image.
     */
    public String getSpritePath() {
        String stateName = state.name().toLowerCase();
        String typeName = type.getName().toLowerCase();
        return "Textures/" + typeName + "_" + stateName + ".png";
    }
}
