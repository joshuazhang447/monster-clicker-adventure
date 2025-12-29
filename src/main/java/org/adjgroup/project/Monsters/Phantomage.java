package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Phantomage extends MonsterRegular {
    private final int ID = 7; // Incrementing the ID

    public Phantomage() {
        this.setName("Phantomage");
        this.setHealthBoost(197); // Example health boost for a potentially magical enemy
        this.setGoldDropBoost(191); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID7); // Assuming you have an ID7 animation for Phantomage
    }

    public Phantomage(double healthBoost, double goldBoost) {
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
        return "Phantomage" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}