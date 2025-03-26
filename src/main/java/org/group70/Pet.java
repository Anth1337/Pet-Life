package org.group70;

/**
 * Stores the attributes of the virtual pet.
 * <p>
 *
 * </p>
 */
public class Pet {
    // Basic Stats
    private String name;
    private PetType type;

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
    public int vetAvailable;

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
    }


    /**
     * Changes the state of the pet.
     * @param newState The pet state to be changed to.
     */
    private void setState(PetState newState) {
        this.state = newState;
    }

    /**
     * Changes the pet state to sleeping.
     */
    public void goToBed() {
        setState(PetState.SLEEPING);
    }

    /**
     * Feeds the pet, increasing its fullness.
     * @param food The type of food.
     */
    /*
    public void feed(Food food) {
        hunger += food.getValue();
        if(hunger > maxHunger) hunger = haxHunger;
    }
     */

    /**
     * Gives a gift to the pet, increasing its happiness.
     * @param gift The type of gift.
     */
    /*
    public void gift(Gift gift) {
        happiness += gift.getValue();
        if(happiness > maxHappiness) happiness = maxHappiness;
    }
     */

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
}
