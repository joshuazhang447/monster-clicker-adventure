package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class GhostRegent extends MonsterRegular {
    private final int ID = 20; // Incrementing the ID

    public GhostRegent() {
        this.setName("Ghost Regent");
        this.setHealthBoost(27); // Example health boost - "Ghost Regent" suggests a powerful leader, but perhaps not as strong as a King
        this.setGoldDropBoost(20); // Example gold drop boost
        this.setHP(20 + getHealthBoost()); // Minimum health is 20
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID20); // Assuming you have an ID20 animation
    }

    public GhostRegent(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        this.setHP(20 + healthBoost);
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Ghost Regent" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}