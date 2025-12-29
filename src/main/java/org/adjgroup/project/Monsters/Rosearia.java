package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Rosearia extends MonsterRegular {
    private final int ID = 26; // Incrementing the ID

    public Rosearia() {
        this.setName("Rosearia");
        this.setHealthBoost(4); //7-9 Health
        this.setGoldDropBoost(5); //2-4 Gold
        this.setHP(30 + getHealthBoost()); // Minimum health is 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID26); // Assuming you have an ID26 animation
    }

    public Rosearia(double healthBoost, double goldBoost) {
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
        return "Rosearia" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}