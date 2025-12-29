package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Bladewing extends MonsterRegular {
    private final int ID = 40; // The revised ID

    public Bladewing() {
        this.setName("Bladewing");
        this.setHealthBoost(37); // Example health boost - Blades and wings suggests agility and power
        this.setGoldDropBoost(32); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID40); // Assuming you have an ID40 animation
    }

    public Bladewing(double healthBoost, double goldBoost) {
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
        return "Bladewing" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}