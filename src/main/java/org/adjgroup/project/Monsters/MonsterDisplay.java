package org.adjgroup.project.Monsters;

import javafx.scene.image.ImageView;

public class MonsterDisplay {
    private ImageView imageView;
    private Object monster; // Can be of type Crow, IroncladVarnis, etc.

    public MonsterDisplay(Object monster, ImageView imageView) {
        this.monster = monster;
        this.imageView = imageView;
    }

    public MonsterDisplay(Crow crow, javafx.scene.image.ImageView animation) {

    }

    public MonsterDisplay(IroncladVarnis ironcladVarnis, javafx.scene.image.ImageView animation) {

    }

    public MonsterDisplay(Werewolf werewolf, javafx.scene.image.ImageView animation) {

    }

    public javafx.scene.image.ImageView getImageView() {
        return imageView;
    }

    public Object getMonster() {
        return monster;
    }
}
