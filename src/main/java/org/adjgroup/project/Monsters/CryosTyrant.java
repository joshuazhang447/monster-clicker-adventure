package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class CryosTyrant extends MonsterRegular {
    private final int ID = 21; // Incrementing the ID

    public CryosTyrant() {
        this.setName("Cryos Tyrant");
        this.setHealthBoost(222); // Example health boost - "Cryos Tyrant" should be a formidable boss-level enemy
        this.setGoldDropBoost(151); // Example gold drop boost - a significant reward for defeating such a powerful foe
        this.setHP(30 + getHealthBoost()); // Minimum health is now 30
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID21); // Assuming you have an ID21 animation
    }

    public CryosTyrant(double healthBoost, double goldBoost) {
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
        return "Cryos Tyrant" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}