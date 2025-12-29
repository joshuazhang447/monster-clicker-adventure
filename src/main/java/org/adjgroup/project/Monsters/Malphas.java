package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Malphas extends MonsterRegular {
    private final int ID = 34; // Incrementing the ID

    public Malphas() {
        this.setName("Malphas");
        this.setHealthBoost(40); // Example health boost - Malphas implies high power, resilience, and danger.
        this.setGoldDropBoost(35); // Example gold drop boost - High risk, high reward.
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID34); // Assuming you have an ID34 animation
    }

    public Malphas(double healthBoost, double goldBoost) {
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
        return "Malphas" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}