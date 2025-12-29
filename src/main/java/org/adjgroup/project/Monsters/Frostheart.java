package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Frostheart extends MonsterRegular {
    private final int ID = 9; // Incrementing the ID

    public Frostheart() {
        this.setName("Frostheart");
        this.setHealthBoost(299); // Example health boost for a potentially formidable enemy
        this.setGoldDropBoost(186); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID9); // Assuming you have an ID9 animation for Frostheart
    }

    public Frostheart(double healthBoost, double goldBoost) {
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
        return "Frostheart" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}