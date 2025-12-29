package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Beacon extends MonsterRegular {
    private final int ID = 22; // Incrementing the ID

    public Beacon() {
        this.setName("Beacon");
        this.setHealthBoost(220); // Example health boost - A "Beacon" should be resilient
        this.setGoldDropBoost(148); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID22); // Assuming you have an ID22 animation
    }

    public Beacon(double healthBoost, double goldBoost) {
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
        return "Beacon" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}