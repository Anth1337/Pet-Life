package org.group70;

/**
 * @author Campbell Carlisle
 * <p>
 *     This enum class represents the three different options for pets. Users are able to choose one of
 *     three pet types, which will influence the attributes the pet has. This is implemented using enums, where
 *     each enum has different values for each pet attribute.
 * </p>
 */

public enum PetType {

    DOG("Dog", 85, 100, 100, 95, 0.4, 1.2, 0.6),
    CAT("Cat", 95, 90, 90, 100, 0.8, 1.0, 0.8),
    DRAGON("Dragon", 100, 95, 80, 85, 1.0, 0.8, 1.3);

    private final String name;
    private final int maxHealth;
    private final int maxHappiness;
    private final int maxHunger;
    private final int maxSleep;
    private final double happinessDecayRate;
    private final double hungerDecayRate;
    private final double sleepDecayRate;

    /**
     * A type of pet, each with varying attributes dependent on which pet is selected.
     * @param name The name of the type of pet.
     * @param health The maximum health the pet can have.
     * @param happiness The maximum happiness level the pet can have.
     * @param fullness How full the pet is able to be.
     * @param sleep The maximum amount of rest the pet can have.
     * @param happinessDecayRate The rate at which the pets happiness level diminishes by.
     * @param fullnessDecayRate The rate at which the pets fullness level diminishes by.
     * @param sleepDecayRate The rate at which the pets rest level diminishes by.
     */
    PetType(String name, int health, int happiness, int fullness, int sleep,
            double happinessDecayRate, double fullnessDecayRate, double sleepDecayRate) {
        this.name = name;
        this.maxHealth = health;
        this.maxHappiness = happiness;
        this.maxHunger = fullness;
        this.maxSleep = sleep;
        this.happinessDecayRate = happinessDecayRate;
        this.hungerDecayRate = fullnessDecayRate;
        this.sleepDecayRate = sleepDecayRate;
    }

    /**
     * @return The name of the type of pet.
     */
    public String getName() {
        return name;
    }

    // Rest of Getters
    public int getMaxHealth() {
        return maxHealth;
    }

    public int getMaxHappiness() {
        return maxHappiness;
    }

    public int getMaxHunger() {
        return maxHunger;
    }

    public int getMaxSleep() {
        return maxSleep;
    }

    public double getHappinessDecayRate() {
        return happinessDecayRate;
    }

    public double getHungerDecayRate() {
        return hungerDecayRate;
    }

    public double getSleepDecayRate() {
        return sleepDecayRate;
    }
}
