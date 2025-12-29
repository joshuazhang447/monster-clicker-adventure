package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Xylar extends MonsterRegular {
    private final int ID = 35; // Incrementing the ID

    public Xylar() {
        this.setName("Xylar");
        this.setHealthBoost(37); // Example health boost - Xylar's size and alien nature suggests substantial health.
        this.setGoldDropBoost(32); // Example gold drop boost - Rewarding players for facing the unknown.
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID35); // Assuming you have an ID35 animation
    }

    public Xylar(double healthBoost, double goldBoost) {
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
        return "Xylar" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}