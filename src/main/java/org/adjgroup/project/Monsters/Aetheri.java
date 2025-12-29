package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Aetheri extends MonsterRegular {
    private final int ID = 39; // Incrementing the ID

    public Aetheri() {
        this.setName("Aetheri");
        this.setHealthBoost(166); // Example health boost - Aetheri suggests a high level of magical energy and power
        this.setGoldDropBoost(99); // Example gold drop boost - Aetheri being powerful means a higher reward
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID39); // Assuming you have an ID39 animation
    }

    public Aetheri(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        this.setHP(30 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Aetheri" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}