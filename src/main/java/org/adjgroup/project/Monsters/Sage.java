package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Sage extends MonsterRegular {
    private final int ID = 30; // Incrementing the ID

    public Sage() {
        this.setName("Sage");
        this.setHealthBoost(125); // Example health boost - Powerful magic, but perhaps less physical strength
        this.setGoldDropBoost(88); // Example gold drop boost - Wisdom can be quite valuable
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID30); // Assuming you have an ID30 animation
    }

    public Sage(double healthBoost, double goldBoost) {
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
        return "Sage" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}