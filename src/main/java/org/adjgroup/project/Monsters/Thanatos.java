package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class Thanatos extends MonsterRegular {
    private final int ID = 12; // Incrementing the ID

    public Thanatos() {
        this.setName("Thanatos");
        this.setHealthBoost(95); // Example health boost - Thanatos, the personification of death, should be powerful
        this.setGoldDropBoost(66); // Example gold drop boost - a significant foe might yield greater rewards
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID12); // Assuming you have an ID12 animation
    }

    public Thanatos(double healthBoost, double goldBoost) {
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
        return "Thanatos" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}