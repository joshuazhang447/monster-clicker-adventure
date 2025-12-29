package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Pyreheart extends MonsterRegular {
    private final int ID = 8; // Incrementing the ID

    public Pyreheart() {
        this.setName("Pyreheart");
        this.setHealthBoost(298); // Example health boost for a potentially powerful enemy
        this.setGoldDropBoost(184); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID8); // Assuming you have an ID8 animation for Pyreheart
    }

    public Pyreheart(double healthBoost, double goldBoost) {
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
        return "Pyreheart" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}