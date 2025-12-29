package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Voltarius extends MonsterRegular {
    private final int ID = 41;

    public Voltarius() {
        this.setName("Voltarius");
        this.setHealthBoost(41); // Example health boost - Voltarius suggests great power and energy
        this.setGoldDropBoost(36); // Example gold drop boost - Worth the challenge
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID41); // Assuming you have an ID41 animation
    }

    public Voltarius(double healthBoost, double goldBoost) {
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
        return "Voltarius" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}