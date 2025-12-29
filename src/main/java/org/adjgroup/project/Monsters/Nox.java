package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Nox extends MonsterRegular {
    private final int ID = 32; // Incrementing the ID

    public Nox() {
        this.setName("Nox");
        this.setHealthBoost(80); // Example health boost - Shadows and plant? Let's give it a solid number!
        this.setGoldDropBoost(49); // Example gold drop boost
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID32); // Assuming you have an ID32 animation
    }

    public Nox(double healthBoost, double goldBoost) {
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
        return "Nox" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}