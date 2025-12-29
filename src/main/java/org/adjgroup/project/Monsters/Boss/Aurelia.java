package org.adjgroup.project.Monsters.Boss;

import org.adjgroup.project.Animations.AnimationLibrary;
import org.adjgroup.project.Monsters.MonsterRegular;

public class Aurelia extends MonsterRegular {
    private final int ID = 55; // Aurelia's ID, incrementing from Celestia

    public Aurelia() {
        this.setName("Aurelia");
        this.setHealthBoost(250); // Slightly higher health boost than Celestia
        this.setGoldDropBoost(70); // Slightly higher gold drop boost than Celestia
        this.setHP(20 + getHealthBoost()); // Bosses start with slightly higher base HP
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost()); // Increased gold drop for bosses
        this.setAnimation(new AnimationLibrary().ID55); // Set Aurelia's animation
    }

    public Aurelia(double healthBoost, double goldBoost) {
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
        return "Aurelia" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}