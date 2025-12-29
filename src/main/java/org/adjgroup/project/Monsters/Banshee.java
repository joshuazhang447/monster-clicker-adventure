package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Banshee extends MonsterRegular {
    private final int ID = 14; // Incrementing the ID

    public Banshee() {
        this.setName("Banshee");
        this.setHealthBoost(194); // Example health boost - banshees are often fragile but dangerous
        this.setGoldDropBoost(124); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID14); // Assuming you have an ID14 animation
    }

    public Banshee(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        setHP(9 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Banshee" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}