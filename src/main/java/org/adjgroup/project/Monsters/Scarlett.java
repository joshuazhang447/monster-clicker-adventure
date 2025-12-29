package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Scarlett extends MonsterRegular {
    private final int ID = 48;

    public Scarlett() {
        this.setName("Scarlett");
        this.setHealthBoost(35); // Scarlet has a good health and drop rate.
        this.setGoldDropBoost(30); // Scarlet has a good health and drop rate.
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID48); // Assuming you have an ID48 animation
    }

    public Scarlett(double healthBoost, double goldBoost) {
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
        return "Scarlett" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}