package org.adjgroup.project.Monsters;

import javafx.scene.image.ImageView;
import org.adjgroup.project.Animations.AnimationLibrary;

public class Crow extends MonsterRegular {
    private final int ID = 2; //This defines the monster ID, this is linked to the image

    //Option 1 constructor, hard code health boost and gold drop boost, updates the total HP and gold drop
    public Crow() {
        this.setName("Crow");
        this.setHealthBoost(3);
        this.setGoldDropBoost(2);
        this.setHP(getHP()+getHealthBoost());
        this.setGoldDrop(getGoldDropBoost()+getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID2);
    }

    //Option 2 Constructor, could randomize the health
    public Crow(double healthBoost, double goldBoost) {
        this.setName("Crow");
        this.setHealthBoost(healthBoost);
        this.setGoldDropBoost(goldBoost);
        this.setHP(getHP()+getHealthBoost());
        this.setGoldDrop(getGoldDropBoost()+getGoldDropBoost());
        this.setAnimation(new AnimationLibrary().ID2);
    }

    //Get the ID for sprite
    public int getID() {
        return ID;
    }

    //Info dump for debugging
    @Override
    public String toString() {
        return "Crow" +
                "\nID: " + ID +
                "\nHP: " + getHP() +
                "\nGoldDrop: " + getGoldDrop() + "\n";

    }


}
