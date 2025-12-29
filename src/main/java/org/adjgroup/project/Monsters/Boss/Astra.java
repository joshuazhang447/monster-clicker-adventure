package org.adjgroup.project.Monsters.Boss;

import org.adjgroup.project.Animations.AnimationLibrary;
import org.adjgroup.project.Monsters.MonsterRegular;

public class Astra extends MonsterRegular {
    private final int ID = 56; // Astra's ID, incrementing from Aurelia

    public Astra() {
        this.setName("Astra");
        this.setHealthBoost(213); // Slightly higher health boost than Aurelia
        this.setGoldDropBoost(55); // Slightly higher gold drop boost than Aurelia
        this.setHP(20 + getHealthBoost()); // Bosses start with slightly higher base HP
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost()); // Increased gold drop for bosses
        this.setAnimation(new AnimationLibrary().ID56); // Set Astra's animation
    }

    public Astra(double healthBoost, double goldBoost) {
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
        return "Astra" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}