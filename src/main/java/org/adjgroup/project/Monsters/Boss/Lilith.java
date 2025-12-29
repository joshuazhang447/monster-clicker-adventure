package org.adjgroup.project.Monsters.Boss;

import org.adjgroup.project.Animations.AnimationLibrary;
import org.adjgroup.project.Monsters.MonsterRegular;

public class Lilith extends MonsterRegular {
    private final int ID = 58; // Lilith's ID, incrementing from Electra

    public Lilith() {
        this.setName("Lilith");
        this.setHealthBoost(107); // Slightly higher health boost than Electra
        this.setGoldDropBoost(46); // Slightly higher gold drop boost than Electra
        this.setHP(20 + getHealthBoost()); // Bosses start with slightly higher base HP
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost()); // Increased gold drop for bosses
        this.setAnimation(new AnimationLibrary().ID58); // Set Lilith's animation
    }

    public Lilith(double healthBoost, double goldBoost) {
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
        return "Lilith" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}