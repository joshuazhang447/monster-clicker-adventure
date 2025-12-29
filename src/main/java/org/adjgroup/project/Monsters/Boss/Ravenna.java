package org.adjgroup.project.Monsters.Boss;

import org.adjgroup.project.Animations.AnimationLibrary;
import org.adjgroup.project.Monsters.MonsterRegular;

public class Ravenna extends MonsterRegular {
    private final int ID = 51; // Ravenna's ID

    public Ravenna() {
        this.setName("Ravenna");
        this.setHealthBoost(311); // Boss level health boost
        this.setGoldDropBoost(91); // Boss level gold drop boost
        this.setHP(20 + getHealthBoost()); // Bosses start with slightly higher base HP
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost()); // Increased gold drop for bosses
        this.setAnimation(new AnimationLibrary().ID51); // Set Ravenna's animation
    }

    public Ravenna(double healthBoost, double goldBoost) {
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
        return "Ravenna" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}