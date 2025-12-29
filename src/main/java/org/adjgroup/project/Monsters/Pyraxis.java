package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Pyraxis extends MonsterRegular {
    private final int ID = 42;

    public Pyraxis() {
        this.setName("Pyraxis");
        this.setHealthBoost(43); // Example health boost - The combination of regal nature and fiery power grants this one a good HP and Gold
        this.setGoldDropBoost(38); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID42); // Assuming you have an ID42 animation
    }

    public Pyraxis(double healthBoost, double goldBoost) {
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
        return "Pyraxis" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}