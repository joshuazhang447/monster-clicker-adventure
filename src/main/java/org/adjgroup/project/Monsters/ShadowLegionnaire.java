package org.adjgroup.project.Monsters;

import org.adjgroup.project.Animations.AnimationLibrary;

public class ShadowLegionnaire extends MonsterRegular {
    private final int ID = 10; // Incrementing the ID

    public ShadowLegionnaire() {
        this.setName("Shadow Legionnaire");
        this.setHealthBoost(98); // Example health boost for a formidable armored foe
        this.setGoldDropBoost(66); // Example gold drop boost
        this.setHP(9 + getHealthBoost());
        this.setGoldDrop(getGoldDropBoost() + getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID10); // Assuming you have an ID10 animation
    }

    public ShadowLegionnaire(double healthBoost, double goldBoost) {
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
        return "ShadowLegionnaire" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";
    }
}