package org.adjgroup.project.Monsters.Boss;

import org.adjgroup.project.Animations.AnimationLibrary;
import org.adjgroup.project.Monsters.MonsterRegular;

public class Regina extends MonsterRegular {
    private final int ID = 61; // Regina's ID, incrementing from Luna

    public Regina() {
        this.setName("Regina");
        this.setHealthBoost(84); // Highest health boost - Final Boss
        this.setGoldDropBoost(31); // Highest gold drop boost - Final Boss
        this.setHP(20 + getHealthBoost()); // Bosses start with slightly higher base HP
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost()); // Increased gold drop for bosses
        this.setAnimation(new AnimationLibrary().ID61); // Set Regina's animation
    }

    public Regina(double healthBoost, double goldBoost) {
        setHealthBoost(healthBoost);
        setGoldDropBoost(goldBoost);
        setHP(20 + healthBoost); // Bosses start with slightly higher base HP
        setGoldDrop(goldBoost + goldBoost);
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Regina" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}